# Supermarket Receipt

This is supposed to represent a fragment of a larger system used in a supermarket. It contains the code for calculating the price of a shopping cart full of items, including any discounts, and printing the receipt. The production code in 'src/main/java' contains all the business logic.

Supermarket offers are surprisingly fiddly: three for the price of two, ten percent off, two for a fixed price, five for a fixed price... and what happens when you buy four, or six, or sixteen? These are just the kind of rules that are easy to get slightly wrong, and expensive when you do.

## Your task

You'd like to write tests especially for all the various kinds of discount listed in the enum 'SpecialOfferType'.

The code here is a library, not a program, so to get you started there is a test rig, 'src/test/java/org/texttest/tutorial/supermarket/TestRig.java'. It reads three csv files from its working folder, containing the product catalog, the special offers and the shopping cart. It calls the production code to check out the cart, then prints the outcome in the form of the receipt.

- 'catalog.csv': name,unit,price - where unit is a 'ProductUnit' ('Each' or 'Kilo')
- 'offers.csv': name,offer,argument - where offer is a 'SpecialOfferType' (e.g. 'TenPercentDiscount')
- 'cart.csv': name,quantity - one item per line

A missing file means "nothing of that kind". Don't worry too much about the argument column in 'offers.csv': it's not always used.

The TextTest config file is set up to use this test rig, and there are samples of the three kinds of csv file in 'src/test/texttest'. TextTest copies the nearest of each file into each test's sandbox, so a test folder only needs the files that make its scenario different. You should add tests for all the various kinds of discount.

## Running the tests

The TextTest config file is in 'src/test/texttest', and your tests go there too. Compile the code and the test rig, then start TextTest from this folder:

	$ ../gradlew testRig
	$ texttest -d src/test/texttest

'../gradlew testRig' also writes the file 'build/test-rig.args', which tells 'java' where to find the compiled classes (see 'src/test/texttest/config.sr'). TextTest doesn't compile anything, so run '../gradlew testRig' again if you change the code.
To compile and run all the tests in the console, use:

	$ ../gradlew texttest

## Understanding test results

Once you have a good set of tests, here's another exercise: what do your tests tell you when the code changes? In 'src' there are some variants of the code, 'exercise1' to 'exercise6', each with something different about it. Some are bugs, and some might just be changes that someone made on purpose. 'exercise0' has all of them together.

Compile one of them in place of the normal code, and run your tests against it. For example, for 'exercise1':

	$ ../gradlew testRig -Pexercise=1
	$ texttest -d src/test/texttest

For each one, look at which tests fail, and how. Did the program crash, or did it print a different receipt? Is the difference a bug, or a change that's OK, so you'd approve the new results? What would you ask the person who made the change? Try to decide before you look at the code in 'src/exercise1/java'.

To go back to the normal code, compile without '-Pexercise':

	$ ../gradlew testRig
