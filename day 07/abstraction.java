public class abstraction{
    public static void main(String[] args){
            animals a=new dog();
            animals a1=new kangroo();
            a.run();
            a1.run();
    }
}
abstract class animals{
    abstract void walk();
    abstract void run();
}
class dog extends animals{
    void walk(){
     System.out.println("i am a dog walking with 4 legs");
    }
     void run(){
     System.out.println("i am a dog running with 4 legs");
    }
}
class kangroo extends animals{
    void walk(){
     System.out.println("i am a kangroo walking with 2 legs");
    }
     void run(){
     System.out.println("i am a kangroo running with 2 legs");
    }
}