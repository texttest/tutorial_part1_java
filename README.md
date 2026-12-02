# TextTest Tutorial part 1

This is the Java version: the programs to be tested are written in Java and built with Gradle.

## Instructions
Do the exercises in the order below. Look at the branch 'with_tests' for sample solutions.

For each exercise, change directory into the subfolder and start texttest there, with the tests in 'src/test/texttest' (see below). An initial texttest config file is provided there. The basic idea is to test the program given as 'executable'. Your tests should cover all the main functionality of the program and pass reliably. There may be additional instructions in a readme file in the exercise folder.

## Building the programs

You need JDK 17 or later to run Gradle (if JDK 17 itself isn't installed, Gradle downloads it to compile with), and [TextTest](https://texttest.org).

Each exercise follows the usual Gradle layout: the program is in 'src/main/java', and the TextTest tests go in 'src/test/texttest'. The config file there names the program's Java main class, and TextTest runs it with 'java' on the classes Gradle compiled. Compile them before you start texttest, and again whenever you change the code. From the exercise folder:

    ../gradlew classes
    texttest -d src/test/texttest

A few exercises also need some test code compiling, and use a different command instead of '../gradlew classes': their README says which.

To compile and run all the tests of an exercise in the console instead, use:

    ../gradlew texttest

On Windows use `..\gradlew.bat` instead of `../gradlew`.

## Exercises

* Hello World - hello_world
* Credit Card Validator - credit_card_validator
* ACME startup - acme_startup
* Minesweeper - minesweeper
* Log Dump - log_dump
* Search and Replace - search_replace
* Supermarket Receipt - supermarket_receipt
