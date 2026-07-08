public class nextinterface {
    public static void main(String[] args) {
        Car c1;
        c1=new kia();
        c1.drive();
    }
}
interface Car{
    void drive();
}
class Thar implements Car{
    @Override 
    public void drive(){
        System.out.println("my Thar is running");
    }
}
class kia implements Car{
    @Override
    public void drive(){
        System.out.println("my kia car is running");
    }
}