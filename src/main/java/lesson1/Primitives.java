package lesson1;

public class Primitives {

    public static void main(String[] args) {


        //Целочисленный тип данных

        //byte -128 till 127
        byte MyFirstVariable = 34;
        System.out.println(MyFirstVariable);

       //short -32768 till 32767
        short MyFirstsShort = 1234;
/*
        //int
        //long
        int x;
         x = 13;
         x = 14;
         System.out.println(x);
*/


         int x1, x2, x3;
         x1 = x2 =x3 = 10;
         System.out.println("x1 = " +x1 + "x2 = " + x2 + "x3 = " +x3 );


         //Числа с плавающей точкой

        float MyFloat = 6.07F;

        double MyDouble = 3.07F;
        // = - * /
        System.out.println("===========================");

        int x = 12;
        int y = 13;
        int z = x-y;
        System.out.println(z);


        System.out.println((double) 12/2);

//Остаток от деления %

       System.out.println(12%5);

       System.out.println("==================================");



    }
}
