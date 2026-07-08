
public class overload {
    public static void main(String[] args) {
        employeeRecord eR=new employeeRecord();
        employeeRecord eR1=new employeeRecord("tanuj pant",1,"bca");
        employeeRecord eR2=new employeeRecord("tanuj pant",2);
        employeeRecord eR3=new employeeRecord("tanuj pant");
        System.out.println("name: " + eR1.name + " ID: " + eR1.eId+ " branch name: " + eR1.branchName + " ");
    }
}
class employeeRecord{
 String name;
 int eId;
 String branchName;

 employeeRecord(){
    System.out.println("welcome to the records of employee");
 }
 employeeRecord(String name,int eId,String branchName){
    this.name=name;
    this.eId=eId;
    this.branchName=branchName;
 }
 employeeRecord(String name,int eId){
    this.name=name;
    this.eId=eId;
 }
 employeeRecord(String name){
    this.name=name;
 }
}