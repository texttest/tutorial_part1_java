# Hello World

Every programmer's first program, and a good first program to test. It prints a greeting to the console, and that's all it does.

It may look too simple to need a test, but that is what makes it a good place to start. With nothing else to think about, you can get to know TextTest itself: how it runs a program, how it shows you what the program printed, and how you tell it "yes, that's right" by approving the output. Then try changing the greeting in the code, and see what TextTest makes of it.

There is a walkthrough of testing a Hello World program in the [TextTest Hello World tutorial](http://texttest.org/tutorials/hello_world.html). Its program is written in Python, but the steps in TextTest are the same.

## Running the program

From this folder:

	$ ../gradlew -q run

## Running the tests

The TextTest config file is in 'src/test/texttest', and your tests go there too. Compile the program, then start TextTest from this folder:

	$ ../gradlew classes
	$ texttest -d src/test/texttest

TextTest runs the compiled classes with 'java' (see 'src/test/texttest/config.hello'). It doesn't compile them, so run '../gradlew classes' again if you change the code.
To compile and run all the tests in the console, use:

	$ ../gradlew texttest
