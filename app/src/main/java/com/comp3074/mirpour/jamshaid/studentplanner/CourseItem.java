package com.comp3074.mirpour.jamshaid.studentplanner;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "courses")
public class CourseItem {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String name;
    public String day;
    public String startTime;
    public String endTime;

    public CourseItem(int id, String name, String day, String startTime, String endTime) {
        this.id = id;
        this.name = name;
        this.day = day;
        this.startTime = startTime;
        this.endTime = endTime;
    }
}
