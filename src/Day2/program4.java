/*
Problem 4 — Power & Square Root
 Write a program that: Takes one number Prints: Square root Square Cube Use Math class
*/
package src.Day2;
import java.util.Scanner;
public class program4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a = sc.nextInt();
        System.out.println("square root of " + a+ "is:"+Math.sqrt(a));
        System.out.println("cube of " + a+ "is:"+Math.pow(a,3));
    }
}
