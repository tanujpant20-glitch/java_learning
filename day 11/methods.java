public class methods {
    public static void main(String[] args) throws  CloneNotSupportedException{
        student s1=new student();
        student s2=new student();

        System.out.println(s1.equals(s2));

        System.out.println(s1.hashCode());

        System.out.println(s1.getClass());

        System.out.println(s1 instanceof student);

       forclone f1=new forclone();
       f1.clone();
    }
}
class student{
    student()
    {
        System.out.print("hello world");
    }
}
class forclone implements Cloneable{
    public Object clone() throws CloneNotSupportedException{
        return super.clone();
    }
}