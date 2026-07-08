public class first {
    public static void main(String[] args) {
        example e1 = new example();
        example.inner a1 = new example.inner();
        a1.fun(e1);
    }
}
class example{
     String name="tanuj";
    static class inner{
      void fun( example e1){
      System.out.print("hello: "+ e1.name);
      }
    }
}