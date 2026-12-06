# Student Planner - COMP3074

**Group P20 | Final Implementation**  
**Team:** Jamshaid Mirpour and Fredy Godoy

Student Planner is an Android app for keeping track of classes and homework. Students can manage a weekly class schedule and assignments without needing an account or internet connection.

## Features

- Dashboard highlights the next class (or the class currently in progress), the full weekly class schedule, and homework due soon.
- Add, view, edit, and delete classes with a weekday, start time, and end time.
- Add, view, edit, and delete homework with a due date, due time, and linked class.
- Mark homework complete or incomplete and see overall progress.
- Data is saved locally with Room, so it remains after the app is closed and reopened.
- When a class is renamed, its homework continues to link to it. When a class is deleted, its linked homework is also deleted.

## Running the app

1. Open the folder containing `settings.gradle` in Android Studio.
2. Let Gradle finish syncing.
3. Select an Android emulator or Android device and press **Run**.
4. Add a class in **Class Schedule**, then add homework linked to that class.

The project uses Java, Android XML layouts, and the Room database. It compiles with Android SDK 35 and supports Android 7.0 (API 24) and later.

## Testing

The earlier Functional Prototype was tested for adding, editing, deleting, and saving classes and homework across app restarts. The final changes include a next-class preview and chronological class list; use `FINAL_TEST_CHECKLIST.md` to check these changes in the emulator before recording the final video.

## Project files

- `app/src/main/java/com/comp3074/mirpour/jamshaid/studentplanner/` - activities, data models, Room access, and class scheduling logic.
- `app/src/main/res/layout/` - XML screen layouts.
- `app/src/main/AndroidManifest.xml` - application activities.

Google Calendar synchronization and reminders were listed as optional or future features in the team's design proposal; they are not included in this version.
