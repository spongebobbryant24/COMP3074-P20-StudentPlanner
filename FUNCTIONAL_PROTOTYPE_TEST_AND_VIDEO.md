# COMP3074 Student Planner — Functional Prototype test and video checklist

## Before the recording
1. Open this `StudentPlanner` folder in Android Studio and wait for Gradle sync.
2. Run on the emulator. On first launch, example classes and homework appear.
3. Add a test class, close the app fully using Recent Apps, reopen, and confirm it persists.
4. Edit the test class, restart, and confirm its changes persist.
5. Add homework linked to the test class, restart, and confirm it persists.
6. Mark homework completed, restart, and verify the checkbox stays checked.
7. Edit the homework title/due date; restart and verify the change.
8. Delete homework, restart and confirm it remains deleted.
9. Add a second homework item to the test class, delete the test class, and confirm the associated homework is removed too.
10. Verify Dashboard completion count and navigation still work.

## Short video outline (approximately 2–4 minutes; adjust to instructor directions)
- Open the app and demonstrate Dashboard, Class Schedule, Homework, Add/Edit Class, Add/Edit Homework.
- Add a new class; close and reopen the app; show the class persisted.
- Edit that class, add homework for it, and mark it completed.
- Restart the app; show homework and completion are still saved.
- Show the Room files in Android Studio: `PlannerDatabase.java`, `PlannerDao.java`, entity annotations and `PlannerRepository.java`.
- Mention that the app uses local Room/SQLite persistence and that class deletion cascades to associated homework.
- Explain what's completed and what remains planned (e.g., calendar sync/notifications are not implemented).
- End by showing the repository link and describe the actual work done by each teammate accurately.

## Limitations
- Queries run on the main thread as a deliberate simplification for this small prototype; migrate them to an executor/background threads in production.
- No Google Calendar integration or reminder notifications.
- AI-generated scaffolding should be accurately disclosed under course policy.
