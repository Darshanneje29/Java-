// problem 3
/*
Swap Without Third Variable
Write a Java program to swap two integer variables without using a third variable.
*/
package src.Day1;
public class problem3 {
    public static void main(String[] args) {
        int a =10;
        int b= 20;
        System.out.println("Before swapping: a = " + a + ", b = " + b);
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("After swapping: a = " + a + ", b = " + b);
        
    }
}
