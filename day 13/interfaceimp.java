public class interfaceimp {
    public static void main(String[] args) {
        Thar t=new Thar();
        t.drive();
        t.sunroof();
    }
}
interface Car{
    void drive();
}
class Thar implements Car{
    @Override
    public void drive(){
        System.out.print("hello we are driving brrrrrrr........rr\n");
    }
    public void sunroof(){
        System.out.print("i does have a sunroof");
    }
}