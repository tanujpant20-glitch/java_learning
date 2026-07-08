public class stringmethods {
    public static void main(String[] args) {
        String s1=new String();//empty string

        // char arr[]={'A','B','C','D','E'};
        // String s2=new String(arr);
        // System.out.println(s2); //ABCDE

        //  byte arr2[]={98,99,100,101,102};
        // String s4=new String(arr2);
        // System.out.println(s4);//bcdef

        // String s5=new String(arr,0,2);
        // System.out.println(s5);//AB

        // String s6=new String(arr2,0,2);
        // System.out.println(s6);//bc

        //length and emptiness methods

        System.out.println(s1.isEmpty());//returns true if string is empty but it includes all spaces
         System.out.println(s1.isBlank());//returns true if string is empty but ignores all spaces 
        System.out.println(s1.length());//returns enghth of the strings


        //Character Access methods
        System.out.println(s1.charAt(2)); //returns the character at given index
        char[] astring=s1.toCharArray();//return the string into a character array

        //comparison
        String s2="tanuj";
        System.out.println(s1.equals(s2));//returns true if both string content is same
        System.out.println(s1.equalsIgnoreCase(s2));//returns true if strings have same content but by ignoring the cases  of the characters


        //searching
        

    }
}
