public class practise {
    public static void main(String[] args) {
        dog a1 = new dog();
        a1.run();
    }
}
abstract class animals{
    void run(){
        System.out.print("running");
    }
}
class dog extends animals{
    @Override
    void run(){
        System.out.print("running dog");
    }
}