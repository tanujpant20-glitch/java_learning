

public class construct {
    public static void main(String[] args) {
        student s1=new student("tanuj pant", 20, "bca");
       System.out.println("student: " +  s1.name + " age: " + s1.age + "  course: " + s1.course+ " ");
    }
}
class student{
    String name;
    int age;
    String course;

    student(String n,int a,String c){
        name=n;
        age=a;
        course=c;
    }
}