# Credit Card Validator

Mistype one digit of your card number in an online shop, and the page tells you straight away that the number is wrong, before it has asked the bank anything. How does it know?

Credit card numbers have a check built into them: the last digit is chosen so that all the digits pass a simple calculation, the Luhn algorithm. Starting from the rightmost digit, double every second digit, and if that gives a number over 9, add its two digits together. Add up all the digits. If the total is a multiple of 10, the number is valid. A single mistyped digit, or two neighbouring digits swapped, almost always makes the total come out wrong.

The program in this folder does that check. Pass it a credit card number on the command line, and it prints "true" if the number is valid, or "false" if it isn't.

## Your task

Write TextTest tests for the program. A valid card and an invalid one are a good start, but what else might someone type in? And what happens if they don't give a number at all?

## Running the program

From this folder:

	$ ../gradlew -q run --args=79927398713

## Running the tests

The TextTest config file is in 'src/test/texttest', and your tests go there too. Compile the program, then start TextTest from this folder:

	$ ../gradlew classes
	$ texttest -d src/test/texttest

TextTest runs the compiled classes with 'java' (see 'src/test/texttest/config.validator'). It doesn't compile them, so run '../gradlew classes' again if you change the code.
To compile and run all the tests in the console, use:

	$ ../gradlew texttest

## Acknowledgements
This program is a Java port of Python code found on github without a license:

https://github.com/anuragrana/Python-Scripts.git
