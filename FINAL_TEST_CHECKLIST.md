# Final implementation test checklist - COMP3074 Group P20

Run the app on your Pixel emulator before recording the final video. Test with classes and homework that YOU add, rather than relying on sample records.

## Main flows

- [ ] Open Dashboard on a new install: the empty class and homework messages appear without crashing.
- [ ] Add two classes on different days/times; both appear in Schedule ordered by weekday and start time.
- [ ] Return to Dashboard; confirm the Next class box shows the nearest upcoming weekly class (or one currently in progress).
- [ ] Check the Next class preview changes correctly after editing the class day/time.
- [ ] Edit a class name; the updated name appears in Schedule, Dashboard, and homework linked to the class.
- [ ] Add homework linked to each class; check titles, class names, due dates, and times are correct.
- [ ] Edit a homework title, due date, or linked class; reopen to confirm.
- [ ] Mark homework completed, then incomplete; verify the Dashboard progress count.
- [ ] Force-close the app using Recent Apps, then reopen it. Confirm classes, homework, and completion status persist.
- [ ] Delete one homework item; confirm it disappears after reopening.
- [ ] Delete a class containing homework; confirm linked homework is also deleted (cascade).
- [ ] Try saving a class with an empty name and invalid time range; confirm both are rejected.
- [ ] Try saving homework without a class; confirm the app shows the helpful message rather than crashing.
- [ ] Check bottom navigation, back buttons, add/edit forms, and small-screen scrolling.

## Submission

- [ ] Verify changes are committed to the existing GitHub repository; preserve its earlier history.
- [ ] Confirm both teammates' genuine work is represented in Git commits as required by the project specification.
- [ ] Record a video showing the full app, edits, completion, dashboard, and persistence after closing/reopening.
- [ ] Check the video has audible narration and legible emulator text.
- [ ] Submit GitHub link and video according to D2L instructions.

Note: New installations now start with empty lists. Existing installations keep their previously saved database content. Do not uninstall the app unless you intentionally want to clear locally saved data.
