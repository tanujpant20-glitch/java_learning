

public class literalsandnew {
    public static void main(String[] args) {
        String s1="tanuj";
        String s2=new String("tanuj");
        
        // String s1="tanuj";
        // String s2=new String(s1);
        // System.out.print(s1==s2); //false 


        // String s1="tanuj";
        // String s2="tanuj" + " pant";
        // String s3="tanuj pant";
        // System.out.println(s2==s3)//true;


        // String s1="tanuj";
        // String s2=s1;
        // System.out.println(s2==s1)//true;

        
        // String s1="tanuj";
        // String s2="pant";
        s2+=s1;
        System.out.println(s2);
    }
}
