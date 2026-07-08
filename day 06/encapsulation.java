public class encapsulation{
    public static void main(String[] args){
    test t1=new test(14000.8);
    t1.setBalance(3000);
    t1.withdrawl(2500);
    double bal=t1.showBalance();
    System.out.println("Balance is : "+bal);
    }
}
class test{
    private double balance;
    void setBalance(double balance){
        this.balance+=balance;
    }
    test(double balance){
     this.balance=balance;
    }
     void withdrawl(double balance){
        this.balance-=balance;
    }
    double showBalance(){
        return balance;
    }
}