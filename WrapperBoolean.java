package Clases.S6ClasesWrapper;

// Project: WrapperBoolean
// Author: Enoc Mateo
// Last modfied: 3/5/25 at 9:25 PM
// Description: Learn to operators using Bolean wrapper (== and .equals())

public class WrapperBoolean {
    public static void main(String[] args) {

        System.out.println("\n*** WRAPPER BOOLEAN ***");

        // Create Integer for examples
        Integer num1 = 4, num2 = Integer.valueOf(5);
        System.out.println("num1 = " + num1);
        System.out.println("num2 = " + num2);

        // Create the boolean
        Boolean b1 = num2 > num1; // true (5 > 4)

        // Then another form to create Boolean variables
        Boolean b2 = Boolean.valueOf(!b1); // false

        // Using String
        Boolean b3 = Boolean.valueOf("true"); // true

        // in primitive
        boolean b4 = Boolean.valueOf("true").booleanValue();

        // another form
        Boolean b5 = true;

        System.out.println("\nb1 (num2 > num1) = " + b1);
        System.out.println("b2 = Boolean.valueOf(!b1) = " + b2);
        System.out.println(" b1 == b2: " + (b1 == b2)); // Here in Boolean Wrapper, is compare with the values not
        // the instances
        System.out.println("b1.equals(b2) = " + (b1.equals(b2))); // Is equal to do "=="

        System.out.println("b3 (valueOf(String)) = " + b3);
        System.out.println("b4 valueOf(String).booleanValue() = " + b4);
        System.out.println("b5 (primitive assing, type Boolean) = " + b5);

        // With b3
        System.out.println(" b3 == b1: " + (b3 == b1));  // true
        System.out.println("b3.equals(b2) = " + (b3.equals(b2))); // false


    } // End main
} // End Class
