public class staticconcept {
    public static void main(String[] args) {
        student s1=new student("tanuj");
        teacher t1=new teacher();
        t1.namesetter("himanshu");
        System.out.println(t1.namegetter());
    }
}
class student{
    String name;
    final String subject="maths";
    static String schoolname;
    student(String name){
        this.name=name;
    }
    static{
        schoolname="BCIIT";
    }

}
class teacher{
    public String name;
    public String qualification;
    private int salary;
    protected int phoneNo;

    public String namegetter(){
        return name;
    }
    public void namesetter(String name){
        this.name=name;
    }
}