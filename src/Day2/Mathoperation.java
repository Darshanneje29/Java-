package src.Day2;
//  Math operations in java
public class Mathoperation {
    public static void main(String[] args) {
        int a = 1;
        int b = 4;
        System.out.println("maximum of a and b:"+Math.max(a,b));
        System.out.println("minimum of a and b:"+Math.min(a,b));
        System.out.println("square root of a:"+Math.sqrt(a));
        System.out.println("a raised to the power b:"+Math.pow(a,b));
        System.out.println("absolute value of -a:"+Math.abs(-a));
        System.out.println("round value of a.5:"+Math.round(1.5));
        System.out.println("ceiling value of a.3:"+Math.ceil(1.3));
        System.out.println("floor value of a.7:"+Math.floor(1.7));
        // random number between 0 and 100
        int randomNum = (int)(Math.random() * 101); 
        System.out.println("random number between 0 and 100:"+randomNum);
    }
}
