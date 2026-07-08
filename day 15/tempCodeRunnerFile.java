public class genericswithextend {
    public static void main(String[] args) {
        bank b1<Integer>=new bank<>();
        b1.setAccountNumber(10);
    }
}
class bank<B extends Number>{
   B accountNumber;

   void setAccountNumber(B accountNumber)
   {
    this.accountNumber=accountNumber;
   }

}