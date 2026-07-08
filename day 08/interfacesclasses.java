public class interfacesclasses{
    public static void main(String[] args) {
        car c1=new mahindra(); 
        c1.drive();
        c1.cabOff();
        c1.breaking();
    }
}
interface car{
    void drive();
    void cabOff();
    void breaking();
}
class mahindra implements car{
    @Override
    public void drive(){
        System.out.print("i am driving car");
    }
    @Override
    public void cabOff(){
         System.out.print(" car is off");
    }
    @Override
     public void breaking(){
         System.out.print(" slow the speed driver is applying breaks");
    }

}