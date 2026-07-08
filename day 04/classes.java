public class classes {
   public static void main(String[] args) {
       studentName s1=new studentName();
       s1.name="tanuj";
       s1.markAttendance();
   } 
}
class studentName{
    String name;
    int age;
    int sal;
    int attendance=1;
    void markAttendance(){
        attendance++;
        System.out.println("Attendance marked by " + name + "Total attendance: " + attendance );
    }
}
