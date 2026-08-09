package Clases.S6ClasesWrapper;

// Project: AutoBoxingUnboxingInteger
// Author: Enoc Mateo
// Last modified: 3/4/25 at 7:01 PM
// Description: For to learn the different between auto and unboxing of integer instance or primitive

public class AutoBoxingUnboxingInteger {
    public static void main(String[] args) {

        System.out.println("AUTOBOXING AND UNBOXING OF INTEGER CLASS\n*Exercise is sum even or odd numbers*\n");

        // First, create the list int or integer

        // Method 1:
        int[] listInt1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20};

        // Method 2:
        Integer[] listInt2 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20};

        // Method 3 (More explicity):
        Integer[] listInt3 = {Integer.valueOf(1), Integer.valueOf(2), Integer.valueOf(3),
                Integer.valueOf(4), Integer.valueOf(5), 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20}; // ...

        // And so with the all numbers...

        // A brief exercise, i want sum the even or odd number, right!

        // Create the variable
        int add = 0;

        // With ForEach
        for (Integer number : listInt1) {
            if (number % 2 == 0) { // Number has refered to Integer instance, not to primitive
                // With instance refert that number variable is created with (Integer Object)
                add += number;     // This addition is for the odd numbers
            }
        }
        System.out.println("The addition using foreach is: " + add);

        // Update the variable
        add = 0;

        // This second for is only for, not foreach
        for (int i = 0; i < listInt2.length; i++) {
            if (listInt2[i].intValue() % 2 == 0) {
                add += listInt2[i].intValue(); // number has refered with instance Integer, but here is change
                // to primitive, because the ".intValue()" is change of Integer object to int(a primitive variable)
            }
        }
        System.out.println("The addition using for is: " + add);

        // Update variable
        add = 0;

        // Using for-each one more time, and last time jeje
        for (Integer number : listInt3) {
            if (number.intValue() % 2 != 0) { // similary to second for, the explicit form, using for-each
                add += number.intValue();     // This addition is for the odd numbers
            }
        }
        System.out.println("The addition using the last for-each is: " + add);

        // BONUS
        // Update the variable
        add = 0;

        // Using for-each
        for (int number : listInt3) {
            if (number % 2 == 0) { // Implicit mode, more fast, and used!
                add += number;
            }
        }
        System.out.println("**Bonus**\nThe last addition is: " + add + " (check de loop ;) )");

    } // End main
} // End Class
