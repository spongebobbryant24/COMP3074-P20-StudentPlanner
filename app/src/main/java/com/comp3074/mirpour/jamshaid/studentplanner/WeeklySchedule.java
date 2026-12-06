package com.comp3074.mirpour.jamshaid.studentplanner;

import java.util.Calendar;
import java.util.List;
import java.util.Locale;

/** Finds the next scheduled weekly class, including one already in progress. */
public final class WeeklySchedule {
    private WeeklySchedule() { }

    public static final class NextClass {
        public final CourseItem course;
        public final boolean inProgress;
        public final int daysAway;
        public final long startMillis;

        private NextClass(CourseItem course, boolean inProgress, int daysAway, long startMillis) {
            this.course = course;
            this.inProgress = inProgress;
            this.daysAway = daysAway;
            this.startMillis = startMillis;
        }

        public String dayLabel() {
            if (inProgress) return "Happening now";
            if (daysAway == 0) return "Today";
            if (daysAway == 1) return "Tomorrow";
            if (daysAway == 7) return "Next " + course.day;
            return course.day;
        }
    }

    /** Uses the device's local time; weekly classes repeat every seven days. */
    public static NextClass findNextClass(List<CourseItem> courses, Calendar now) {
        if (courses == null || courses.isEmpty()) return null;
        NextClass best = null;
        long bestEndMillis = Long.MAX_VALUE;
        long currentTime = now.getTimeInMillis();

        for (CourseItem course : courses) {
            int targetDay = calendarDay(course.day);
            int startMinutes = parseTime(course.startTime);
            int endMinutes = parseTime(course.endTime);
            if (targetDay == -1 || startMinutes < 0 || endMinutes <= startMinutes) continue;

            int daysAhead = (targetDay - now.get(Calendar.DAY_OF_WEEK) + 7) % 7;
            Calendar start = (Calendar) now.clone();
            start.add(Calendar.DAY_OF_YEAR, daysAhead);
            start.set(Calendar.HOUR_OF_DAY, startMinutes / 60);
            start.set(Calendar.MINUTE, startMinutes % 60);
            start.set(Calendar.SECOND, 0);
            start.set(Calendar.MILLISECOND, 0);

            Calendar end = (Calendar) start.clone();
            end.set(Calendar.HOUR_OF_DAY, endMinutes / 60);
            end.set(Calendar.MINUTE, endMinutes % 60);

            boolean ongoing = daysAhead == 0 && start.getTimeInMillis() <= currentTime
                    && end.getTimeInMillis() > currentTime;
            if (ongoing) {
                // A currently running class takes priority over a future class.
                if (best == null || !best.inProgress || end.getTimeInMillis() < bestEndMillis) {
                    best = new NextClass(course, true, 0, start.getTimeInMillis());
                    bestEndMillis = end.getTimeInMillis();
                }
                continue;
            }

            if (start.getTimeInMillis() <= currentTime) {
                start.add(Calendar.DAY_OF_YEAR, 7);
                daysAhead += 7;
            }

            if (best == null || (!best.inProgress && start.getTimeInMillis() < best.startMillis)) {
                best = new NextClass(course, false, daysAhead, start.getTimeInMillis());
            }
        }
        return best;
    }

    public static int dayOrder(String day) {
        int calendarDay = calendarDay(day);
        return calendarDay == -1 ? 7 : (calendarDay + 5) % 7; // Monday=0, Sunday=6
    }

    private static int calendarDay(String day) {
        if (day == null) return -1;
        switch (day.trim().toLowerCase(Locale.ROOT)) {
            case "sunday": return Calendar.SUNDAY;
            case "monday": return Calendar.MONDAY;
            case "tuesday": return Calendar.TUESDAY;
            case "wednesday": return Calendar.WEDNESDAY;
            case "thursday": return Calendar.THURSDAY;
            case "friday": return Calendar.FRIDAY;
            case "saturday": return Calendar.SATURDAY;
            default: return -1;
        }
    }

    private static int parseTime(String time) {
        if (time == null || !time.matches("\\d{2}:\\d{2}")) return -1;
        int hours = Integer.parseInt(time.substring(0, 2));
        int minutes = Integer.parseInt(time.substring(3, 5));
        return hours < 24 && minutes < 60 ? hours * 60 + minutes : -1;
    }
}
