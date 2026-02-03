/* Problem 1 – Type Casting
Write a Java program that: Stores an integer number Converts it into double Converts that double into int Prints all three values */
package src.Day1;
public class problem1 {

    public static void main(String[] args) {
        int i = 42; // integer number
        double d = (double) i ; // converting int to double
        int j = (int) d; // converting double back to int
        System.out.println("Integer: " + i);
        System.out.println("Double: " + d); 
        System.out.println("Converted back to Integer: " + j);    
    }
}
