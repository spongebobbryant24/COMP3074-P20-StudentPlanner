# Student Planner

**COMP3074 – Mobile Application Development I**  
**Group P20 | Functional Prototype**

Student Planner is an Android app for keeping track of classes and homework. It has a dashboard for checking the schedule and upcoming work, a class schedule, and a homework list.

The app is built with Java and XML layouts. For the functional prototype, we added a Room database so changes are saved on the device instead of being lost when the app closes.

## Features

- View saved classes on the dashboard and in the class schedule.
- Add, edit, and delete classes, including their day and start/end times.
- Add, edit, and delete homework assignments linked to a class.
- Mark homework as complete or incomplete.
- Keep classes, homework, and completion status after closing and reopening the app.
- Remove homework linked to a class when that class is deleted.

## Running the project

1. Open the project folder in Android Studio (the folder containing `settings.gradle`).
2. Let Gradle sync and install any missing SDK components if prompted.
3. Select an Android emulator or connected device.
4. Click **Run** to launch the app.

The project uses Android SDK 35 for compilation and supports Android 7.0 (API 24) and newer.

## Testing

We tested the main class and homework actions in the emulator:

- Adding, editing, and deleting a class
- Adding and editing homework
- Marking homework as completed
- Deleting homework
- Closing and reopening the app to confirm that saved changes remain
- Checking that classes added to the schedule also appear on the dashboard

## Project structure

- `app/src/main/java/com/comp3074/mirpour/jamshaid/studentplanner/` – activities, models, and database code
- `app/src/main/res/layout/` – XML screen layouts
- `app/src/main/res/values/` – shared resources
- `app/src/main/AndroidManifest.xml` – application and activity settings

The Room database is handled through `PlannerDatabase.java`, `PlannerDao.java`, and `PlannerRepository.java`.

## Current scope

This is the functional prototype for the course project. Calendar synchronization, account sign-in, and notifications are not part of this version.
