# Log Dump

When something goes wrong on a server, the first thing anyone asks for is the logs. This program makes that easy: it gathers the error logs of several applications and puts them all together in one archive file, 'logs.zip', ready to send to whoever is investigating.

It expects to find the log files under your home directory. That makes it awkward to test: a test that depends on the files in your own home directory would give different results for everyone who runs it, and might even pick up real logs.

## Your task

Write TextTest tests that check the program makes an archive with the right files in it.

You will need to provide some log files for the program to collect. Their contents isn't important (they can be empty). Your tests should use an environment variable to give the program a path under the control of TextTest, instead of using files in your home directory. Look in the code to see which one.

The program doesn't print anything about what's in the archive it made, so you'll also need a way to look inside it. In 'src/test/java' there is a small program, 'ReadDump', that prints the names and sizes of the files in an archive. The idea is that your tests can use it to check that the archive has the right contents.

## Running the program

From this folder:

	$ ../gradlew -q run

It writes 'logs.zip' in this folder. To see what's in it:

	$ ../gradlew testClasses
	$ java -cp build/classes/java/test org.texttest.tutorial.logdump.ReadDump logs.zip

## Running the tests

The TextTest config file is in 'src/test/texttest', and your tests go there too. Compile the program and 'ReadDump', then start TextTest from this folder:

	$ ../gradlew testClasses
	$ texttest -d src/test/texttest

TextTest runs the compiled classes with 'java' (see 'src/test/texttest/config.ld'). It doesn't compile them, so run '../gradlew testClasses' again if you change the code.
To compile and run all the tests in the console, use:

	$ ../gradlew texttest
