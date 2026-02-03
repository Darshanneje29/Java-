/* Data types in Java
--two main types of data types in Java:
1. Primitive Data Type
2.Non-primitive Data Type
--Primitive Data Types:
byte,short,int,long,float,char,boolean,double
--Non-primitive Data Types:
String,Arrays,Class,Interface
*/ 
package src.Day1;
public class Datatypes{
    public static void main(String[]args){
        // Primitive Data Types
        byte b = -100;
        System.out.println(b);

        short s = 10000;
        System.out.println(s);

        int i = 12;
        System.out.println(i);

        long l = 123456789L;
        System.out.println(l);

        float f = 5.23f;
        System.out.println(f);

        char c = 'd';
        System.out.println(c);

        boolean bool = true;
        System.out.println(bool);

        double d = 19.23;
        System.out.println(d);

        // Non-primitive Data Type
        String str = "hey guys";
        System.out.println(str);

        int[]arr={1,2,3,4,5};
        for(int i1 = 0; i1 < arr.length; i1++) {
            System.out.println(arr[i1]);
        }
    }
}