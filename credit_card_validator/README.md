# Credit Card Validator

Mistype one digit of your card number in an online shop, and the page tells you straight away that the number is wrong, before it has asked the bank anything. How does it know?

Credit card numbers have a check built into them: the last digit is chosen so that all the digits pass a simple calculation, the Luhn algorithm. Starting from the rightmost digit, double every second digit, and if that gives a number over 9, add its two digits together. Add up all the digits. If the total is a multiple of 10, the number is valid. A single mistyped digit, or two neighbouring digits swapped, almost always makes the total come out wrong.

The program in this folder does that check. Pass it a credit card number on the command line, and it prints "true" if the number is valid, or "false" if it isn't:

```
../gradlew -q run --args=79927398713
```

## Your task

Write TextTest tests for the program. A valid card and an invalid one are a good start, but what else might someone type in? And what happens if they don't give a number at all?

See the [top-level README](../README.md) for how to compile the program and start TextTest.

## Acknowledgements

This program is a Java port of Python code found on GitHub without a license:

https://github.com/anuragrana/Python-Scripts.git
