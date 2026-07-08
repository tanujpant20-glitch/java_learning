

public class recursion {
    public static void main(String[] args) {
        printSum(10);
    }
    static void printSum(int n){
        if(n==0)
            return;
        else{
            printSum(n-1);
            System.out.println(n);
        }
    }
}
