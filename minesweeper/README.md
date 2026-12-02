# Minesweeper

Compile the program first. From this folder:

	$ ../gradlew classes

Run the program with the --help option for information on how to use it:

	$ ../gradlew -q run --args=--help

Note there is a sample input file here 'sample_input.txt' which has the right format to be sent to standard input:

	$ ../gradlew -q run < sample_input.txt

The TextTest config file and tests are in 'src/test/texttest'. Start TextTest from this folder with:

	$ texttest -d src/test/texttest

TextTest runs the compiled classes with 'java' (see 'src/test/texttest/config.ms'). It doesn't compile them, so run '../gradlew classes' again if you change the code.
To compile and run all the tests in the console, use:

	$ ../gradlew texttest
