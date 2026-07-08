public class inherit {
    public static void main(String[] args) {
        dog a = new dog();
        a.walk();
    }
}
class animals{
    void walk(){
        System.out.println("i am walking trrrrrttrrttrrtrtt.trrrrrttrrttrrtrtt..trrrrrttrrttrrtrtt.");
    }
}
class dog extends animals{
    void bark(){
        System.out.println("bawww bawww");
    }
}