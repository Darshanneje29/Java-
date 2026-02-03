//problem 2
/*Problem 2 – Character to ASCII Write a program that: Stores a character 
Prints its ASCII value Adds 3 to its ASCII value Prints the new character */
package src.Day1;
public class problem2 {
    public static void main(String[] args) {
        char c = 'A'; // storing a character
        int ASCII = (int)c;
        System.out.println("Character: " + c);
        System.out.println("ASCII value: " + ASCII); // printing ASCII value

        int ASCII_value = ASCII + 3 ;
        char ch = (char)ASCII_value; // converting back to character
        System.out.println("New ASCII value after adding 3: " + ASCII_value);
        System.out.println("New Character: " + ch);
    }
}
