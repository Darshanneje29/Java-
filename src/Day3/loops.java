package src.Day3;
// loops in java
public class loops {
    public static void main(String[]args){
        // for loop
        for(int i=0 ; i<3 ; i++){
            System.out.println(i);
        }
        // nested for loop 
        for(int i =0 ; i<5 ; i++){
            System.out.println("Outer: " + i);
            for(int j=5 ; j>=0 ; j--){
              System.out.println(" Inner: " + j);  
            }
        }
        System.out.println("for loop is done");

        // while loop
        int a = 0;
        while(a<5){
            System.out.println(a);
            a++;
        }
        // do while loop
        int b = 0;
        do { 
            System.out.println(b);
            b++;
        } while (b == 0);
        // for each loop
        String[] cars ={"Volvo", "BMW", "Ford", "Mazda"};
        for(String car: cars){
            System.out.println(car);
        }
    }
}
