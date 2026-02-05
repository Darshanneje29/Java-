package Day3;
// program 3
/*
Sum of First N Numbers
 You are given a number N. Task: 
 Find sum of: 1 + 2 + 3 + ... + N
*/
public class program3{
    public static void main(String[]args){
        int n = 10;
        int sum = 0;
        for(int j=1; j<=n; j++){
            sum=sum+j;
        }
        System.out.println("The sum of first " + n + " numbers is: " + sum);
    }
}