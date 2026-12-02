package org.texttest.tutorial.creditcard;

/**
 * Checks whether a credit card number is valid, using the Luhn algorithm.
 * Ported from a Python script by PythonCircle.Com:
 * https://www.pythoncircle.com/post/485/python-script-8-validating-credit-card-number-luhns-algorithm/
 */
public class CreditCardValidator {

    private static final String USAGE = """
            usage:
                credit_card_validator credit_card_number

            example:
                credit_card_validator 34678253793
            """;

    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.print(USAGE);
            System.exit(1);
        }
        System.out.println(isValid(args[0]));
    }

    /**
     * Starting from the rightmost digit, double every second digit, and if that gives a number
     * over 9, add its two digits together. The number is valid if the sum of all the digits is a
     * multiple of 10.
     */
    public static boolean isValid(String cardNumber) {
        int sum = 0;
        for (int position = 0; position < cardNumber.length(); position++) {
            int digit = toDigit(cardNumber.charAt(cardNumber.length() - 1 - position), cardNumber);
            if (position % 2 == 1) {
                digit = sumDigits(digit * 2);
            }
            sum += digit;
        }
        return sum % 10 == 0;
    }

    private static int sumDigits(int number) {
        return number % 10 + number / 10;
    }

    private static int toDigit(char character, String cardNumber) {
        int digit = Character.digit(character, 10);
        if (digit < 0) {
            throw new IllegalArgumentException("Not a credit card number: '" + cardNumber + "'");
        }
        return digit;
    }
}
