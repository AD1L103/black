/*import java.util.Scanner;

    public class Main  {
        public static void main(String[] args){
          Scanner scanner = new Scanner(System.in);

          Student studentAdil = new Student();
          studentAdil.name = "Adil";
          studentAdil.age = 17;
          studentAdil.group = "SE-2606";
            System.out.println(
                    studentAdil.name +" "
                            +
                    studentAdil.group+" "
                            +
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

import java.sql.SQLOutput;

/*
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner =new Scanner(System.in);
        Paint Paint1 = new Paint("The Creation of Adam " , 518 , "Michelangelo");
        System.out.print(Paint1.name);
        System.out.print(Paint1.age);
        System.out.print(Paint1.artist);

    }
}*/
public class Main{
    public static void main(String[] args){
        Student ramazan = new Student("Ramazan",18);
        ramazan.setName("Ramazan");
        System.out.println(ramazan.getName());
        ramazan.setAge(18);
        System.out.println(ramazan.getAge());
    }
}