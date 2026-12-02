# ACME Startup

The Acme Service is the kind of program that runs on a server somewhere: when it starts, it initializes itself, runs some checks and then waits for connections. Like most services, it writes a log of what it's doing as it goes, so whoever looks after it can see that it started up properly.

This one only pretends to be a service: it logs the steps of starting up, and then stops. But its log output has something in common with the real thing, and that is what makes it interesting to test.

## Your task

Write a TextTest test that checks the service starts up properly. Run the program twice and compare the output. What would happen if you approved the output of one run, and then ran the test again? What could you tell TextTest so that the test passes every time it's run, but would still fail if the service started up differently?

## Running the program

From this folder:

	$ ../gradlew -q run

## Running the tests

The TextTest config file is in 'src/test/texttest', and your tests go there too. Compile the program, then start TextTest from this folder:

	$ ../gradlew classes
	$ texttest -d src/test/texttest

TextTest runs the compiled classes with 'java' (see 'src/test/texttest/config.acme'). It doesn't compile them, so run '../gradlew classes' again if you change the code.
To compile and run all the tests in the console, use:

	$ ../gradlew texttest
