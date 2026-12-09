------------------------------------------------------------------------
This is the project README file. Here, you should describe your project.
Tell the reader (someone who does not know anything about this project)
all they need to know. The comments should usually include at least:
------------------------------------------------------------------------

Minecraft Speed-Bridge & Habit Tracker

What This Project Does
- **Question:** How do sleep, warming up in Minecraft (`preMine`), eating while playing (`food`), room noise, and location affect my speed-bridging time (`mineTime`)?
- **My Guess:** Getting 7+ hours of sleep, warming up first, and playing in a quiet room will give me faster speed-bridge times (lower seconds).

Data File (`oop data.txt`)
Each line is one speed-bridge run with 10 pieces of info:
1. `timetTested` - Time the run finished
2. `homework/studying` - Hours of homework done
3. `screenTime` - Total screen hours
4. `food` - Eating while playing (`true` or `false`)
5. `Where` - Location (`dorm`, `library`, `home`, `lounge`)
6. `date` - Date of the run
7. `noise` - Room noise level (dB)
8. `preMine` - Warmed up in Minecraft earlier (`true` or `false`)
9. `Sleep` - Hours of sleep
10. `mineTime` - Speed-bridge time in seconds (lower = faster)

 Files & Classes
- `ActivityLog.java` - Main parent class (abstract) that holds the data and checks for bad numbers.
- `fullSet.java` - Normal weekday run (extends `ActivityLog`).
- `WeekendMineSet.java` - High-rest / weekend run (extends `ActivityLog`).
- `InvalidHabitDataException.java` - Custom error if someone types negative hours or bad numbers.
- `dataExtracter.java` - Reads `oop data.txt`, saves new runs, and stores data in maps and sets.
- `HabitAnalyzer.java` - Calculates averages, best/worst runs, location averages, and correlations.
- `grapghs.java` - Draws the bar chart comparing sleep and bridge times.
- `HabitTrackerApp.java` - Runs the program and opens the window (GUI).
