package src.Day1;
// Typecasting in Java
// widening Typecasting (automatically) - converting a smaller type to a larger type size
// narrowing Typecasting (manually) - converting a larger type to a smaller size type
public class Typecasting {
    public static void main(String[] args) {
        //int to double and float
        int a = 10;
        System.out.println("Integer value: " + a);
        double d = (double)a;
        System.out.println("Int to Double: " + d);
        float f = (float)a;
        System.out.println("Int to Float: " + f);

        // double and float to int
        float f1 = 12.4f;
        double d1 = 122.3d;
        System.out.println(f1+""+d1);

        int i = (int) f1;
        int i1 = (int) d1;
        System.out.println(i+""+i1);
    }
}
