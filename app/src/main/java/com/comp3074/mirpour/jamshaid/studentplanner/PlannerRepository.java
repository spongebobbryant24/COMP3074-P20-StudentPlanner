package com.comp3074.mirpour.jamshaid.studentplanner;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.room.Room;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

/**
 * Functional Prototype data-access layer: Room/SQLite backed persistence.
 * Keeps the UI prototype's existing method signatures and five screens intact.
 * For this small course prototype, DAO calls run synchronously on the UI thread;
 * a production application should use an executor/async architecture.
 */
public final class PlannerRepository {
    private static volatile PlannerDao dao;

    private PlannerRepository() { }

    public static synchronized void initialize(Context context) {
        if (dao != null) return;
        Context appContext = context.getApplicationContext();
        PlannerDatabase db = Room.databaseBuilder(appContext, PlannerDatabase.class,
                "student_planner.db")
                .allowMainThreadQueries() // Small prototype; move queries off UI thread in production.
                .build();
        PlannerDao databaseDao = db.plannerDao();
        SharedPreferences prefs = appContext.getSharedPreferences("student_planner_setup", Context.MODE_PRIVATE);
        if (!prefs.getBoolean("initial_data_added", false)) {
            // Sample data appears on a new install, but never reappears after deletion.
            // Preserve any existing database contents if preferences were reset separately.
            if (databaseDao.countCourses() == 0) {
                db.runInTransaction(() -> {
                    int mobileId = (int) databaseDao.insertCourse(
                            new CourseItem(0, "COMP3074", "Monday", "10:00", "11:30"));
                    int mathId = (int) databaseDao.insertCourse(
                            new CourseItem(0, "Math", "Tuesday", "13:00", "14:30"));
                    int englishId = (int) databaseDao.insertCourse(
                            new CourseItem(0, "English", "Wednesday", "09:00", "10:00"));
                    databaseDao.insertHomework(new HomeworkItem(0, "Math Worksheet",
                            dateAfterDays(1), "17:00", mathId, false));
                    databaseDao.insertHomework(new HomeworkItem(0, "Essay Draft",
                            dateAfterDays(2), "23:59", englishId, false));
                    databaseDao.insertHomework(new HomeworkItem(0, "COMP3074 Lab",
                            dateAfterDays(4), "23:59", mobileId, false));
                });
            }
            prefs.edit().putBoolean("initial_data_added", true).apply();
        }
        dao = databaseDao;
    }

    private static PlannerDao storage() {
        if (dao == null) {
            throw new IllegalStateException("PlannerRepository.initialize(context) must be called before accessing data");
        }
        return dao;
    }

    private static String dateAfterDays(int days) {
        Calendar c = Calendar.getInstance();
        c.add(Calendar.DAY_OF_MONTH, days);
        return new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(c.getTime());
    }

    public static ArrayList<CourseItem> getCourses() {
        return new ArrayList<>(storage().getCourses());
    }

    public static ArrayList<HomeworkItem> getHomework() {
        return new ArrayList<>(storage().getHomework());
    }

    public static CourseItem findCourse(int id) {
        return storage().findCourse(id);
    }

    public static HomeworkItem findHomework(int id) {
        return storage().findHomework(id);
    }

    public static CourseItem saveCourse(CourseItem data) {
        if (data.id == 0) {
            data.id = (int) storage().insertCourse(data);
        } else if (storage().updateCourse(data) == 0) {
            throw new IllegalArgumentException("Class does not exist");
        }
        return data;
    }

    public static HomeworkItem saveHomework(HomeworkItem data) {
        if (findCourse(data.courseId) == null) {
            throw new IllegalArgumentException("Please choose an existing class");
        }
        if (data.id == 0) {
            data.id = (int) storage().insertHomework(data);
        } else if (storage().updateHomework(data) == 0) {
            throw new IllegalArgumentException("Homework item does not exist");
        }
        return data;
    }

    public static void deleteCourse(int id) {
        storage().deleteCourse(id);
    }

    public static void deleteHomework(int id) {
        storage().deleteHomework(id);
    }

    public static void markCompleted(int id, boolean completed) {
        storage().markCompleted(id, completed);
    }

    public static String className(int courseId) {
        CourseItem course = findCourse(courseId);
        return course == null ? "Unknown class" : course.name;
    }

    public static int completedCount() {
        return storage().completedCount();
    }
}
