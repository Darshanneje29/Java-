package src.Day2;
// conditions in java 
public class Conditions {
    public static void main(String[] args) {
        // if-else conditions 
        int age = 23 ; 
        if (age > 18){
            System.out.println("You are eligible to vote");
        }
        else{
            System.out.println("You are not eligible to vote");
        }

        //
        int time = 22;

        if (time < 12) {
            System.out.println("Good morning.");
        } else if (time < 18) {
            System.out.println("Good day.");
        } else {
            System.out.println("Good evening.");
        }

        // short hand if-else (ternary operator)
        int number = 10;
        String result = (number%2==0) ? "EVEN" : "ODD";
        System.out.println(result);

        // switch case
        int day = 4;
        switch(day){
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid day");
        }

        
    }
}
