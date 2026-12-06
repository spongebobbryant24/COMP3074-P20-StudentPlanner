package com.comp3074.mirpour.jamshaid.studentplanner;

import android.os.Bundle;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;

public class MainActivity extends BaseActivity {
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        setupScreen("Dashboard", "Your school day at a glance", "home");
        findViewById(R.id.openSchedule).setOnClickListener(v -> goTo(ClassScheduleActivity.class));
        findViewById(R.id.openHomework).setOnClickListener(v -> goTo(HomeworkActivity.class));
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshDashboard();
    }

    private void refreshDashboard() {
        ArrayList<CourseItem> courses = PlannerRepository.getCourses();
        showNextClass(courses);
        showSavedClasses(courses);

        ArrayList<HomeworkItem> pending = new ArrayList<>();
        for (HomeworkItem item : PlannerRepository.getHomework()) {
            if (!item.completed) pending.add(item);
        }

        setHomeworkPreview(R.id.homeworkOneName, R.id.homeworkOneDue, pending, 0);
        setHomeworkPreview(R.id.homeworkTwoName, R.id.homeworkTwoDue, pending, 1);
        int total = PlannerRepository.getHomework().size();
        ((TextView) findViewById(R.id.progressText))
                .setText(PlannerRepository.completedCount() + " of " + total + " homework items completed");
    }

    /** The next weekly class is shown separately from the complete schedule. */
    private void showNextClass(ArrayList<CourseItem> courses) {
        TextView title = findViewById(R.id.nextClassTitle);
        TextView details = findViewById(R.id.nextClassDetails);
        WeeklySchedule.NextClass next = WeeklySchedule.findNextClass(courses, Calendar.getInstance());

        if (next == null) {
            title.setText("No upcoming class");
            details.setText("Add your first class in the Class Schedule screen.");
            return;
        }

        title.setText(next.course.name);
        details.setText(next.dayLabel() + " • " + FormatUtils.displayTime(next.course.startTime)
                + " – " + FormatUtils.displayTime(next.course.endTime));
    }

    /** The Dashboard reflects every saved class, including newly added/edited classes. */
    private void showSavedClasses(ArrayList<CourseItem> courses) {
        android.widget.LinearLayout list = findViewById(R.id.dashboardScheduleList);
        list.removeAllViews();
        courses.sort((a, b) -> {
            int byDay = Integer.compare(WeeklySchedule.dayOrder(a.day), WeeklySchedule.dayOrder(b.day));
            if (byDay != 0) return byDay;
            return a.startTime.compareTo(b.startTime);
        });

        if (courses.isEmpty()) {
            android.widget.TextView placeholder = new android.widget.TextView(this);
            placeholder.setText("No classes yet. Add a class in the Schedule screen.");
            placeholder.setTextColor(getColor(R.color.muted));
            placeholder.setTextSize(15);
            list.addView(placeholder);
            return;
        }

        for (int i = 0; i < courses.size(); i++) {
            if (i > 0) {
                android.view.View divider = new android.view.View(this);
                android.widget.LinearLayout.LayoutParams dividerParams =
                        new android.widget.LinearLayout.LayoutParams(-1, dp(1));
                dividerParams.setMargins(0, dp(14), 0, dp(14));
                divider.setBackgroundColor(getColor(R.color.line));
                list.addView(divider, dividerParams);
            }

            CourseItem course = courses.get(i);
            android.widget.TextView name = new android.widget.TextView(this);
            name.setText(course.name);
            name.setTextSize(16);
            name.setTypeface(android.graphics.Typeface.DEFAULT,
                    android.graphics.Typeface.BOLD);
            name.setTextColor(getColor(R.color.ink));
            list.addView(name);

            android.widget.TextView time = new android.widget.TextView(this);
            time.setText(course.day + " • " + FormatUtils.displayTime(course.startTime)
                    + " – " + FormatUtils.displayTime(course.endTime));
            time.setTextSize(14);
            time.setTextColor(getColor(R.color.muted));
            android.widget.LinearLayout.LayoutParams timeParams =
                    new android.widget.LinearLayout.LayoutParams(-1, -2);
            timeParams.topMargin = dp(5);
            list.addView(time, timeParams);
        }
    }

    private void setHomeworkPreview(int titleId, int dueId,
                                    ArrayList<HomeworkItem> pending, int index) {
        TextView title = findViewById(titleId);
        TextView due = findViewById(dueId);

        if (index >= pending.size()) {
            title.setText(index == 0 ? "You're all caught up!" : "No other pending homework");
            due.setText(index == 0 ? "Add homework or mark items as complete." : "");
            due.setTextColor(getColor(R.color.muted));
            return;
        }

        HomeworkItem item = pending.get(index);
        title.setText(item.title);

        String details = PlannerRepository.className(item.courseId) + " • Due "
                + FormatUtils.displayDate(item.dueDate) + " at "
                + FormatUtils.displayTime(item.dueTime);

        boolean overdue = FormatUtils.isPastDeadline(
                item.dueDate, item.dueTime, System.currentTimeMillis());

        due.setText(overdue ? getString(R.string.overdue_homework_details, details) : details);
        due.setTextColor(getColor(overdue ? R.color.red : R.color.muted));
    }
}