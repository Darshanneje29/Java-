package src.Day3;
// program 4
/*
--Count Digits of a Number--
Given a number: 78945
Task: Find how many digits it has. Think About: Repeatedly remove last digit Increase counter
*/
public class program4 {
    public static void main(String[] args) {
        int num = 78945;
        int count = 0;
        while(num>0){
            num = num/10;
            count++;
        }
        System.out.println("The number of digits is: " + count);
    }
}
