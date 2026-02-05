package src.Day3;
// program 5
/*
--Reverse a Number--
Given a number: 12345
*/
public class program5 {
    public static void main(String[] args) {
        int num = 12345;
        int rev = 0;
        while(num>0){
            int lastDigit = num%10;
            rev = rev*10 + lastDigit;
            num = num/10;
        }
        System.out.println("The reverse of the number is: " + rev);
    }
}
