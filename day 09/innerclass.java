public class innerclass{
    public static void main(String[] args) {
        outclss o=new outclss();
        outclss.inner a1 = o.new inner();
        a1.fun(o.name);
    }
}
class outclss{
    String name="tanuj";
    class inner{
     void fun(String name){
        System.out.print("name: "+name);
     }
    }
}