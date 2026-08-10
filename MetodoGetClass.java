package Clases.S6ClasesWrapper;

// Project: MetodoGetClass
// Author: Enoc Mateo
// Last modified: 3/5/25 at 12:20 PM
// Description: new topic, .getClass(), and his methods.

import java.lang.reflect.Method;

public class MetodoGetClass {
    public static void main(String[] args) {

        System.out.println("\n*** MetodoGetClass ***");

        // First, I created the String variable, for example
        String varString = "Hello, World!";

        // The .getClass() is type Class so:
        Class varStringClass = varString.getClass();
        System.out.println("varStringClass = " + varStringClass); // show that comes from Class, next to this I
        // watch the name type of variable: Class, package name: java.lang, and getName of class: String

        // Now This new variable has new methods
        System.out.println("varStringClass.getName() = " + varStringClass.getName()); //With this only show the
        // package, without the type variable

        System.out.println("varStringClass.getSimpleName() = " + varStringClass.getSimpleName()); // Only show
        // the name Class (String in this example)

        System.out.println("varStringClass.getPackageName() = " + varStringClass.getPackageName()); // only show
        // the package in String format

        System.out.println("varStringClass.getPackage() = " + varStringClass.getPackage()); // only show
        // the package in package format

        // and if i want to know all methods has this class, use .getMethods(), this return methods variables,
        // so is better to do a route using for each
        for (Method methods : varStringClass.getMethods()) {
            System.out.println("(varStringClass.getMethods) methods = " + methods);
            System.out.println("methods.getName() = " + methods.getName() + "\n"); // more simplify
        } // there are some methods that appears more of one time, and is due to this method give more of one
        // parameter

        // *******************************************************************************************************
        // Another example with Integer class
        var num = Integer.valueOf(70404);

        Class numClass = num.getClass();

        // Show the class complete
        System.out.println("numClass = " + numClass);

        // Now i want to know what is the super class that contain the Integer.
        // Remember that Integer is contain in Number Class, and Number Class is contain in Object Class (all
        // class is contain in Object Class)

        System.out.println("numClass.getSuperclass() = " + numClass.getSuperclass()); // Number

        System.out.println("numClass.getSuperclass().getSuperclass() = " + numClass.getSuperclass().getSuperclass());
        // SuperClass of Number is Object

        // Now I will save in a variable the Object class, for watch the methods
        Class objClass = numClass.getSuperclass().getSuperclass();

        // i need to show the methods of Object Super class, so i need the for
        System.out.println("\nMethods of Object Class");
        for (Method methods : objClass.getMethods()) {
            System.out.println("methods.getName() = " + methods.getName());
        }

    } // End main
} // End Class
