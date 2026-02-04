/* 
Program 2: Even or Odd Using Operators Write a program that:
Takes one number Checks whether it is Even or Odd using modulus operator %
*/
package src.Day2;
public class program2 {
    public static void main(String[] args) {
        int num = 23;
        String result = (num%2==0) ? "Even" : "Odd";
        System.out.println("The number " + num + " is " + result);
    }
}
