/*Problem 4 – Data Loss Demonstration
 Write a program that: Stores a decimal value in double Typecasts it into int Prints both values 
Prints the difference between them */
package src.Day1;
public class problem4 {
    public static void main(String[] args) {
        double d = 123.32;
        int i = (int) d ;
        System.out.println("Double value: " + d);
        System.out.println("Integer value after typecasting: " + i);
        double difference = d - i ;
        System.out.println("Difference between double and int value: " + difference);
    }
}
