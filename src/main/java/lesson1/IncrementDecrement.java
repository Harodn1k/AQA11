package lesson1;

public class IncrementDecrement {
    public static void main(String[] args) {
        System.out.println();

        int a =3;
         //a = a + 1;
        System.out.println(a++);
        System.out.println(a);
System.out.println("=================================");
        //Префиксный инкремент

        int b =3;
        System.out.println(++b);
        System.out.println(b);

System.out.println("===============");
//Постфиксный декремент
        int c =3;
        //a = a + 1;
        System.out.println(c--);
        System.out.println(c);
        System.out.println("=================================");
        //Префиксный декремент

        int r = 3;
        System.out.println(--r);
        System.out.println(r);


        int e = 4;
        e += 5; //e = e+5
        System.out.println(e);







    }
}
