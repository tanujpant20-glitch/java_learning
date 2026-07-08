public class interfacejava8 {
    public static void main(String[] args) {
        defaultethods d=new method();
        d.run();
    }
}
//after java 8 interface

interface defaultethods {
  default void run(){
    System.out.print("hello friends");
  }
    
}
class method implements defaultethods{
    void hello(){
        System.out.println("hello friends!");
    }}