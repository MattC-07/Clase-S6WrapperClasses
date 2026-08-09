package Clases.S6ClasesWrapper;

import java.util.Random;

// Project: ClaseWrapperInteger
// Author: Enoc Mateo
// Last modified: 2/26/25 at 10:22 PM
// Description: Focus in class Integer as references.

public class ClaseWrapperInteger {
    public static void main(String[] args) {

        // There are many forms to create the integer value

        // Integer
        Integer num1 = Integer.valueOf(123); // form1, using instance of and number as parameter
        System.out.println("num1 = " + num1);

        Integer num2 = Integer.valueOf("321"); // form2, using instance of and string as parameter
        System.out.println("num2 = " + num2);

        // integer primitive
        int num3 = Integer.valueOf(456); // using the Integer class for create integer primitive
        System.out.println("num3 = " + num3);


        int num4 = Integer.valueOf(123123).intValue(); // Using integer class, then i convert the value to 
        // integer primitive
        System.out.println("num4 = " + num4);

        short nr = Short.valueOf("" + ((new Random().nextInt(199)))).shortValue();

        byte num5 = Integer.valueOf(Byte.MAX_VALUE + nr).byteValue(); // generate to byte value
        // Therefore in this case there is information loss, because the value is greater than byte limit
        System.out.println("num5 = " + num5);

        // However, i can convert the int to Long, or long to double; byte to short, to the next type that has
        // more capacibility.
        var num6 = Integer.valueOf(Byte.MAX_VALUE + 10).shortValue(); // Is nice
        System.out.println("num6 = " + num6);


    } // End main
} // End Class
