package Clases.S6ClasesWrapper;

// Project: WrapperOperadoresRelacionales
// Author: Enoc Mateo
// Last modified: 3/4/25 at 11:03 PM
// Description: Knowing the difference between the wrapper class and the primitive

public class WrapperOperadoresRelacionales {
    public static void main(String[] args) {

        System.out.println("\nWrapper relational operators");

        // Create the integer wrapper
        Integer int1 = Integer.valueOf(500);

        // Create another integer wrapper
        Integer int2 = int1; // The same number and the same instance

        System.out.printf("Actualy...\nint1:%d\nint2:%d\n", int1, int2);
        System.out.println("int1 == int2? (The references): " + (int1 == int2));
        System.out.println("int1.equals(int2)? (The values): " + (int1.equals(int2)));

        // I will modify the int2 for do it a test

        int2 = 500; // equal in value, but in reference is diferent, int2 appoint to another site of memory and 
        // storage the number

        System.out.printf("\nNow...\nint1:%d\nint2:%d\n", int1, int2);
        System.out.println("int1 == int2? (The references): " + (int1 == int2));
        System.out.println("int1.equals(int2)? (The values): " + (int1.equals(int2)));


        boolean b1 = int1 > int2; // In the explicit form!
        System.out.println("b1 = " + b1);

        //Therefore.. behind this boolean, happen this;
        b1 = int1.intValue() > int2.intValue(); // Transform the wrapper to primitive for do it the comparison.
        System.out.println("b1 = " + b1);

    } // End main
} // End Class
