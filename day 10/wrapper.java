public class wrapper {
    public static void main(String[] args) {
        Integer age=new Integer(67);

        int a=27;
        Integer b=a;//autoboxing

        Integer c=19;
        int y=c; //unboxing

        Integer yourAge=new Integer(27);
        Integer myAge=new Integer(27);
        System.out.print(yourAge==myAge);
    }
}

