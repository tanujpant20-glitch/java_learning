public class genereicsInJava{
    public static void main(String[] args){
     value<Integer> s2=new value<>(5);
     System.out.print(s2.returnvalue());
    }
}
class  value<T>{
    T value;
    value(T value){
        this.value=value;
    }
    public T returnvalue(){
        return this.value;
    } 
}