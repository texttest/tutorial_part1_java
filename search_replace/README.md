# Search and Replace

Every editor can search for some text and replace it with something else. This program does the same from the command line, but carefully: before it changes your file, it shows you exactly what would change (using the 'diff' command), and asks whether that's OK. Only if you answer "yes" does it change the file.

That care is what makes it interesting to test. The program doesn't just print some output: it reads your answer from the keyboard, and it changes a file on disk. A good test needs to give it an answer, and check what happened to the file afterwards, as well as what it printed. And you won't want your tests to change the same file every time they run.

## Your task

Write TextTest tests that cover what the program does: searching, replacing, answering "yes" and "no", and getting its command line wrong. What should be the same in every test run, and what isn't?

The program gives some help text when you run it with no arguments. The file 'fish.txt' is sample test data: try searching for 'dog' and replacing it with 'cat'.

## Running the program

From this folder:

	$ ../gradlew -q run
	$ ../gradlew -q run --args="dog cat fish.txt"

The program uses the 'diff' command to show the changes. It comes with macOS and Linux; on Windows, you'll need one on your PATH, for example the one that comes with Git for Windows.

## Running the tests

The TextTest config file is in 'src/test/texttest', and your tests go there too. Compile the program, then start TextTest from this folder:

	$ ../gradlew classes
	$ texttest -d src/test/texttest

TextTest runs the compiled classes with 'java' (see 'src/test/texttest/config.replace'). It doesn't compile them, so run '../gradlew classes' again if you change the code.
To compile and run all the tests in the console, use:

	$ ../gradlew texttest
