# SpeedSolving.com weekly scramble generator

This repository holds the local tools used to generate SpeedSolving.com Weekly Competition scrambles. The competition website code lives in [speedsolving.com-competitions](https://github.com/MikeHughey1/speedsolving.com-competitions).

The generator is meant to be run on the competition maintainer's machine. It writes one week of scrambles to the clipboard. Those scrambles are then pasted into the site's scramble importer.

## What this repository contains

- `weeklycompscrambler/`: Java program that generates most events with official TNoodle scramble code
- `curvy_copter/`: Curvy Copter scrambler and the lookup tables it needs

The pregenerated 15-puzzle scramble files are kept outside this repository. They contain unused future scrambles for whole years, so they should stay private until those weeks have been held.

## Current local layout

The working copies on the current machine are:

- `D:\Cubing\weeklycompscrambler`
- `D:\Cubing\curvy_copter`
- `D:\Cubing\fifteenscrambles`

`Main.java` currently looks for:

- `d:/Cubing/curvy_copter/curvy_copter_comp_scrambler.py`
- `d:/Cubing/fifteenscrambles/fifteen-YEAR.txt`

`curvy_copter_comp_scrambler.py` currently opens its lookup tables from `d:\Cubing\curvy_copter\`.

If this repository is cloned somewhere else, update those hardcoded paths before generating scrambles.

## Requirements

- Java 21 or another Java version that can run the current Gradle build
- Python 3, available as `python` or `py`
- The private `fifteenscrambles` folder, with a file named `fifteen-YEAR.txt` for the year being generated

## Build

From `weeklycompscrambler`:

```bat
gradlew.bat shadowJar
```

That produces `weeklycompscrambler/build/libs/weeklycompscrambler-1.0-SNAPSHOT.jar`.

## Generate one week

Scrambles through 2026 were already generated with the previous scramblers. This generator refuses years before 2027.

From `weeklycompscrambler`:

```bat
weeklycompscrambler.bat 2027 1
```

The program prints that the clipboard contains the scrambles. Paste them first, then press Enter to end the program.

Each event is written as:

```text
YEAR-WEEK-EVENT
1.&nbsp;&nbsp;&nbsp;scramble<br />
```

Week 53 is valid in 53-week years. The 15-puzzle file uses five scrambles per week, so week 53 uses lines 261 through 265.

## Upload the scrambles

1. Open the site scramble importer for that year and week: `competition/scrambler/weekly.php?year=YEAR&week=WEEK`
2. Paste the clipboard text into the importer
3. Use Generate and Upload

The importer uses the pasted local scrambles, including official FTO from 2027 onward. The browser still generates Kilominx, Redi Cube, and Master Pyraminx.

Do not regenerate a week that already has stored scrambles unless the competition maintainer has decided those scrambles should be replaced.

## Year-end TNoodle update

At the end of each year, check the latest official TNoodle-WCA release. If its scramble code changed, update the `lib-scrambles` version in `weeklycompscrambler/build.gradle` to the version that release uses, rebuild, and use the new generator starting with week 1 of the new year.

Keep one year's scrambles consistent. Do not regenerate an already generated year with a newer scrambler.

## Notes

- Harmless `SLF4J` warnings can appear while generating 4x4 and Square-1 scrambles. They come from solvers that have no logging backend.
- If the Curvy Copter script cannot be started, the Java program skips event 38 and continues with the other events.
- If the 15-puzzle file for that year is missing, generation fails. Keep a private backup of the unused `fifteen-YEAR.txt` files.
