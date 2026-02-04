/* 
Problem 5 — Positive, Negative or Zero
 Write a program that: Takes a number Checks whether it is: Positive Negative Zero
*/
package src.Day2;
import java.util.Scanner;
public class program5 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        String result = (num>0) ? "positive" : (num<0) ? "negative" : "zero";
        System.out.println("The number " + num + " is " + result);
    }
}
