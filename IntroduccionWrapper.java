package Clases.S6ClasesWrapper;

// Project: IntroduccionWrapper
// Author: Enoc Mateo
// Last modified: 2/26/25 at 9:15 PM
// Description: Introduction of the new topic.

public class IntroduccionWrapper {
    public static void main(String[] args) {

        // Reference data type based in primitives types.

        // Each primitive type has to equal value in reference type or class
        // This references types data, provide more functions checks operators and conversions.

        /*
         *           PRIMITIVE TYPE          |           REFERENCES TYPE
         *
         *               byte                                Byte
         *               short                               Short
         *               int                                 Integer
         *               long                                Long
         *               float                               Float
         *               double                              Double
         *               char                                Character
         *               boolean                             Boolean
         *
         */

        // *******************************************************************************************************

        // Integer Class
        System.out.println("\n*** Integer Class ***");
        /*
         * Each numberic type has his own object class
         * and this is like the int has his own Intger Class
         * In the Integer class provide some useful methods inside the Integer Class
         *
         * examples:
         * */

        Integer number1 = Integer.valueOf(543151); // Using the instance
        System.out.println("number1 = " + number1);

        String number1toString = number1.toString(); // Convert to string
        System.out.println("number1toString = " + number1toString);

        int primitiveIntNumber1 = number1.intValue(); // Using int primitive type
        System.out.println("primitiveIntNumber1 = " + primitiveIntNumber1);

        long primitiveLongNumber1 = number1.longValue(); // Using long primitive type
        System.out.println("primitiveLongNumber1 = " + primitiveLongNumber1);

        float primitiveFloatNumber1 = number1.floatValue();// Using float primitive type
        System.out.println("primitiveFloatNumber1 = " + primitiveFloatNumber1);

        double primitiveDoubleNumber1 = number1.doubleValue();// Using double primitive type
        System.out.println("primitiveDoubleNumber1 = " + primitiveDoubleNumber1);

        int stringToInt = Integer.parseInt("42512436");// Convert string number to int
        System.out.println("stringToInt = " + stringToInt);

        // ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^

        // Integer constants, max and min value
        System.out.println("Max value: " + Integer.MAX_VALUE);
        System.out.println("Min value: " + Integer.MIN_VALUE);

        // ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^

        // Statics methods
        int testNumber = 7;
        System.out.println("testNumber = " + testNumber);
        String binaryTestNumber = Integer.toString(testNumber, 2); // Convert to string in base 2 (Binary)
        System.out.println("binaryTestNumber = " + binaryTestNumber);

        String decimalTestNumber = Integer.toString(testNumber); // Convert the number to string, default as
        // decimal
        System.out.println("decimalTestNumber = " + decimalTestNumber);

        // also i could transform the string to number
        // There are 2 form, like primitive or reference
        // 1) Primitive:
        int strToInt = Integer.parseInt("15", 8); // convert 15 string to int in base 8
        System.out.println("strToInt with 8 base = " + strToInt);

        int strToInt2 = Integer.parseInt("7"); // Convert the 7 str to int, for default the convertion is in
        // decimal base
        System.out.println("strToInt2 = " + strToInt2);

        // 2) Reference:
        Integer strToInteger = Integer.valueOf("111", 2); // Convert the string 111 in binary to 7 number in
        // binary (111 == 7 in binary)
        System.out.println("strToInteger binary base = " + strToInteger);

        Integer strToInteger2 = Integer.valueOf("0235"); // Convert to string in decimal base, for
        // default, therefore the 0 don't appears
        System.out.println("strToInteger2 = " + strToInteger2);

        // Using Integer.toString() -> convert number to *String* in 10 base or something else base
        // Using Integer.parseInt() -> convert number to *number* in 10 base or something else base

        // Hay que tener en cuenta que si pongo Integer.valueOf\parseInt("12", 2) -> dara un error ,porque va de
        // 0 a 1, el 2 no hace parse de ese sistema binario. De igual forma con el sistema octal, si ponemos
        // 868, error porque va de 0 a 7, el 8 genera problema
        // ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^

        // Methods of instance

        /* int intValue()
         * long longValue()
         * float floatValue()
         * double doubleValue()
         * String toString()
         * int hashCode()
         * boolean equals(Object obj)
         * byte byteValue()
         * short shortValue()
         */

        // *******************************************************************************************************
        // Long Class
        System.out.println("\n*** Long Class ***");

        /*
        • Each numeric type has its own class of objects, so the long type has the Long class.

        • Just like with the Integer class, many useful functions are implemented within the
        Long class methods.

        Ex.
         */
        // Similary to int

        Long lonG = Long.valueOf(2147483648L); // Using the instance Long
        System.out.println("lonG = " + lonG);

        String strLonG = lonG.toString();// Convert Long to primitive String type
        System.out.println("strLonG = " + strLonG);

        int longToInt = lonG.intValue(); // Convert Long to primitive int type
        System.out.println("longToInt = " + longToInt);

        long longToLong = lonG.longValue();// Convert Long to primitive long type
        System.out.println("longToLong = " + longToLong);

        float longToFloat = lonG.floatValue(); // Convert Long to primitive float type
        System.out.println("longToFloat = " + longToFloat);

        double longToDouble = lonG.doubleValue(); // Convert Long to primitive double type
        System.out.println("longToDouble = " + longToDouble);

        long longToLongg = Long.parseLong("9223372036854775807"); // convert String to primitive long
        System.out.println("longToLongg = " + longToLongg);

        // // ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^

        // Integer constants, max and min value
        /*
        • Long.MIN_VALUE
        • Long.MAX_VALUE
        */

        System.out.println("Max value: " + Long.MAX_VALUE);
        System.out.println("Min value: " + Long.MIN_VALUE);

        // // ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^

        // Static Methods
        /*
         String Long.toString( long l, int base )
         String Long.toString( long l )
         long L.parseLong( String s, int base )
         long L.parseLong( String s )
         Long Long.valueOf( String s, int base )
         Long Long.valueOf( String s )
        */

        // // ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^

        // Methods of instance
        /*
        • int intValue()
        • long longValue()
        • float floatValue()
        • double doubleValue()
        • String toString()
        • int hashCode()
        • booleanequals( Object obj )
        • byte byteValue()
        • short shortValue()
        */

        // *******************************************************************************************************

        // Double Class
        System.out.println("\n*** Double Class ***");

        /*
        • Each numeric type has its own object class, so the double type has the Double class.

        • Just like with the Integer and Long classes, we have several useful functions within the
        Double class methods.

        Ex
        */

        Double doubleReference = Double.valueOf(3.14159); // Using double reference
        System.out.println("doubleReference = " + doubleReference);

        String doubleRefToString = doubleReference.toString(); // convert double Reference to String
        System.out.println("doubleRefToString = " + doubleRefToString);

        double doubleRtoDoublePri = doubleReference.doubleValue(); // convert double Reference to double primitive
        System.out.println("doubleRtoDoublePri = " + doubleRtoDoublePri);

        int doubleRefToDouble = doubleReference.intValue();// convert double Reference to int primitive
        System.out.println("doubleRefToDouble = " + doubleRefToDouble);

        long doubleRefToLong = doubleReference.longValue();// convert double Reference to long primitive
        System.out.println("doubleRefToLong = " + doubleRefToLong);

        float doubleRefToFloat = doubleReference.floatValue();// convert double Reference to float primitive
        System.out.println("doubleRefToFloat = " + doubleRefToFloat);

        double doublePrimitive = Double.parseDouble("314.159E-2");// Create double number using primitive
        System.out.println("doublePrimitive = " + doublePrimitive);

        // ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^

        // Double constants

        /*
         • Double.MIN_VALUE
         • Double.MAX_VALUE
         • Double.POSITIVE_INFINITY
         • Double.NEGATIVE_INFINITY
         */

        // ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^

        // Static methods
        /*
         • Double Double.valueOf( String s )
         • Double Double.valueOf( double d )
         • double Double.parseDouble(String s)
         • String Double.toString(double d )
         • booleanDouble.isNaN( d )
         • booleanDouble.isInfinite( d )
         • long Double.doubleToLongBits( d )
         • double Double.longBitsToDouble( l )
         */

        // ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^

        // Methods of instance
        /*
         • booleanequals(Object o)
         • String toString()
         • int intValue()
         • long longValue()
         • float floatValue()
         • double doubleValue()
         • booleanisNaN()
         • booleanisInfinite()
         • byte byteValue()
         • short shortValue()
         */

        // *******************************************************************************************************

        // Float Class
        System.out.println("\n*** Float Class ***\n...");
        /*
         * Just like with the Double class, several useful functions have been coded within the methods of the
         * Float class.
         *
         * Ex
         * */

        /*
         Float f = Float.valueOf(3.14159F); instance
         String s = f.toString(); instance to string
         double d = f.doubleValue(); instance to double primitive
         int i = f.intValue(); instance to int primitive
         long l = f.longValue(); instance to long primitive
         float j = f.floatValue(); instance to float primitive
         float k = Float.parseFloat("314.159E-2f"); create float value with primitive
        * */

        // *******************************************************************************************************

        // Character Class
        System.out.println("\n*** Character Class ***\n...");

        //• The Character class also has methods for checks and conversions
        // Ex
        Character c = Character.valueOf('A'); // Create the character using the refernce
        System.out.println("c = " + c);

        String s = c.toString(); // Convert the Character to String
        System.out.println("s = " + s);

        char c2 = c.charValue(); // Convert Character (reference) to char (primitive)
        System.out.println("c2 = " + c2);

        char c3 = Character.toLowerCase(c); // Convert the Character to his lowercase character
        System.out.println("c3 = " + c3);

        boolean b = Character.isDigit(c); // Check if the character is a digit
        System.out.println("b = " + b);

        boolean b2 = Character.isAlphabetic(c);
        //Think of Character.isAlphabetic(c) as a detector that checks if a character is part of any alphabet
        // defined in Unicode.
        //This method is very useful when you need to validate that a text input contains only letters,
        // regardless of the language, since it covers a wide range of writing systems.
        System.out.println("b2 = " + b2);

        boolean b3 = Character.isUpperCase(c); // check if the Character is uppercase character
        System.out.println("b3 = " + b3);

        boolean b4 = Character.isLowerCase(c); // check if the Character is lowercase character
        System.out.println("b4 = " + b4);

        boolean b5 = Character.isLetter(c); // Similary to is Alphabetic, but the difference is that isLetter
        // only is true while the character been a letter, for example Ⅷ eight in roman numeral is false for is
        // Letter, but true for isAlphabetic
        System.out.println("b5 = " + b5);

        boolean b6 = Character.isSpaceChar(c); // Check if is white space
        System.out.println("b6 = " + b6);

        boolean b7 = Character.isSpaceChar(' '); // Check if is white space
        System.out.println("b7 = " + b7);

        boolean b8 = Character.isDigit('7');// Check if the character a digit
        System.out.println("b8 = " + b8);

        // ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
        // Static Methods
        /*
        • Conversionesde caracteres
        • Character Character.valueOf( c )
        • char Character.toLowerCase( c )
        • char Character.toUpperCase( c
        */

        // ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
        // Booleans Check
        /*
        • booleanCharacter.isLowerCase( c )
        • booleanCharacter.isUpperCase( c )
        • booleanCharacter.isDigit( c )
        • booleanCharacter.isSpaceChar( c )
        • booleanCharacter.isLetter( c )
        • booleanCharacter.isAlphabetic( c )
        */

        // ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
        // Methods of instance
        /*
        • String toString()
        • char charValue()
        • booleanequals(Object obj)
        */

        // *******************************************************************************************************
        // Boolean Class
        System.out.println("\n*** Boolean Class ***");
        /*
        The primitive boolean also has its associated type Boolean , although in this case there are fewer
        methods implemented than for the rest of the numeric classes.
        */

        Boolean boo1 = Boolean.valueOf(true); // Create boolean using instance
        System.out.println("boo1 = " + boo1);

        Boolean boo2 = Boolean.valueOf("true"); // if is true, return true, otherwise is false
        System.out.println("boo2 = " + boo2);

        String strBoolean = boo1.toString(); // convert boolean value in string
        System.out.println("strBoolean = " + strBoolean);

        boolean boo3 = boo1.booleanValue(); // create boolean using primitive
        System.out.println("boo3 = " + boo3);

        // ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^

        // Boolean constants
        /*
        • Boolean.TRUE
        • Boolean.FALSE
        */

        // ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^

        // Methods of instance
        /*
        • booleanbooleanValue()
        • String toString()
        • booleanequals( Object obj )
        */

    } // End main
} // End Class
