

public class immutable {
    public static void main(String args[]){
     college c1= new college("tanuj", "delhi");
     student s1=new student(1,2,c1); 
    }
}
final class student{
    private final int a;
    private final int b;
    private final college collegeForStudent;
    student(int a,int b,college collegeForStudent){
        this.a=a;
        this.b=b;
        this.collegeForStudent=new college(collegeForStudent.name,collegeForStudent.address);
    }
    int getterA(){
        return this.a;
    }
    int getterB(){
        return this.b;
    }
    public college getCollege(){
        return new college(collegeForStudent.name,collegeForStudent.address);
    }

}
class college{
    String name;
    String address;

    public college(String name,String address) {
        this.name=name;
        this.address=address;
    }
    
}