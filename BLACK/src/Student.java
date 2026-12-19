
public class Student {
    String name;
    int age;
    String group;

    public Student(String name, int age, String group){
        this.age=age;
        this.group=group;
    }
    public Student(String name , int age){
        this.name=name;
        this.age=age;
        this.group="SE-0000";
    }
    public void toStudy(){
        System.out.println(this.name +"is Studying");
    }
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return this.name;
    }
    public void setAge(int age){
        this.age=age;
    }
    public int getAge(){
        return this.age;
    }

}