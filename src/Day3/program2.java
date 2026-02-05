package src.Day3;
// program 2
/* 
    Print Even Numbers from 1 to 50 
    Task: Display all even numbers between 1 and 50. Think About: Loop range How to check even
*/
public class program2 {
    public static void main(String[] args) {
        for(int i=1; i<+50; i++){
            if(i%2==0){
                System.out.println(i);
            }
        }   
    }
}
