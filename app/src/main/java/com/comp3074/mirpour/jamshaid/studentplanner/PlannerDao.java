package com.comp3074.mirpour.jamshaid.studentplanner;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface PlannerDao {
    @Query("SELECT * FROM courses ORDER BY id ASC")
    List<CourseItem> getCourses();

    @Query("SELECT * FROM homework ORDER BY dueDate ASC, dueTime ASC, id ASC")
    List<HomeworkItem> getHomework();

    @Query("SELECT * FROM courses WHERE id = :id LIMIT 1")
    CourseItem findCourse(int id);

    @Query("SELECT * FROM homework WHERE id = :id LIMIT 1")
    HomeworkItem findHomework(int id);

    @Query("SELECT COUNT(*) FROM courses")
    int countCourses();

    @Query("SELECT COUNT(*) FROM homework WHERE completed = 1")
    int completedCount();

    @Insert
    long insertCourse(CourseItem course);

    @Update
    int updateCourse(CourseItem course);

    @Insert
    long insertHomework(HomeworkItem homework);

    @Update
    int updateHomework(HomeworkItem homework);

    // Deleting a course cascades to related homework via the foreign key.
    @Query("DELETE FROM courses WHERE id = :id")
    void deleteCourse(int id);

    @Query("DELETE FROM homework WHERE id = :id")
    void deleteHomework(int id);

    @Query("UPDATE homework SET completed = :completed WHERE id = :id")
    void markCompleted(int id, boolean completed);
}
