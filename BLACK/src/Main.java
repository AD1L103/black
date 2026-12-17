/*
import java.util.Scanner;

public class Main  {
    public static void main(String[] args){
      Scanner scanner = new Scanner(System.in);

      Student studentAdil = new Student();
      studentAdil.name = "Adil";
      studentAdil.age = 17;
      studentAdil.group = "SE-2606";
        System.out.println(studentAdil.name +" "
        + studentAdil.group+" "+
                studentAdil.age);

        Student studentSabina = new Student("Sabina" ,19, "SE-2606");
        System.out.println(studentSabina.name);
        System.out.println(studentSabina.age);
        System.out.println(studentSabina.group);

        Student studentBakbergen = new Student("Bakbergen",18);
        System.out.println(studentBakbergen.name);
        System.out.println(studentBakbergen.age);
    }
}*/


import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner =new Scanner(System.in);
        Paint Paint1 = new Paint("The Creation of Adam " , 518 , "Michelangelo");
        System.out.println(Paint1.name);
        System.out.println(Paint1.age);
        System.out.println(Paint1.artist);

    }
}