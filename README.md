# TextTest Tutorial part 1

A set of exercises for learning [TextTest](https://texttest.org), an approval testing tool. TextTest runs a program, and compares what it prints, and any files it writes, with output you approved earlier. Whenever they differ, the test fails, and you either fix the program or approve the new output.

This is the Java version: the programs to be tested are written in Java and built with Gradle.

## Setup

You need:

- JDK 17 or later, to run Gradle. If JDK 17 itself isn't installed, Gradle downloads it to compile with.
- TextTest. See [texttest.org](https://texttest.org) for how to install it, e.g. `uv tool install texttest` or `pipx install texttest`.

## Doing an exercise

Do the exercises in the order below. Each one is in its own folder, with a README that describes the program and your task.

Each exercise follows the usual Gradle layout: the program is in `src/main/java`, and the TextTest tests go in `src/test/texttest`, where there is already a config file to get you started. Your tests should cover all the main functionality of the program and pass reliably.

TextTest runs the classes Gradle has compiled, so compile them before you start TextTest. From the exercise folder:

```
../gradlew classes
texttest -d src/test/texttest
```

TextTest doesn't compile anything itself, so compile again whenever you change the code. A couple of exercises need a different command instead of `../gradlew classes`: their README says so.

To try the program out yourself, before you write any tests:

```
../gradlew -q run
```

To compile and run all the tests of an exercise in the console, without the TextTest GUI:

```
../gradlew texttest
```

On Windows, use `..\gradlew.bat` instead of `../gradlew`.

## Sample solutions

The branch `with_tests` has sample solutions: the same exercises, with tests. To see what a solution adds to an exercise, compare the branches, e.g.:

```
git diff main with_tests -- minesweeper
```

To run every exercise's tests at once, run `./gradlew texttest` in this folder.

## Exercises

| Exercise | What it practises |
|---|---|
| [Hello World](hello_world) | Running a program, and approving its output |
| [Credit Card Validator](credit_card_validator) | Command line arguments |
| [ACME startup](acme_startup) | Output that's different every time the program runs |
| [Minesweeper](minesweeper) | Standard input, and choosing test cases |
| [Log Dump](log_dump) | Test data, environment variables, and checking the files a program writes |
| [Search and Replace](search_replace) | Answering the program's questions, and checking a file it changed |
| [Supermarket Receipt](supermarket_receipt) | Testing code that isn't a program, with a test rig; and understanding test results |
