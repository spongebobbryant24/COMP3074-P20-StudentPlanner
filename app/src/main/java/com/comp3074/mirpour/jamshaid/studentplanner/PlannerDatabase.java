package com.comp3074.mirpour.jamshaid.studentplanner;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {CourseItem.class, HomeworkItem.class}, version = 1, exportSchema = false)
public abstract class PlannerDatabase extends RoomDatabase {
    public abstract PlannerDao plannerDao();
}
