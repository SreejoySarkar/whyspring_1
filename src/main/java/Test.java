import com.example.Student;

public class Test {
    static void main() {
        IO.println("hiii");


        IO.println("-".repeat(40));
        Student s = new Student("Sree",1234,"kon");
        IO.println(s.getName()+" "+s.getAddress()+" "+s.getPhone());


        IO.println("-".repeat(40));
        Student s2=new Student();
        s2.setName("Deb");
        s2.setPhone(3456);
        s2.setAddress("kol");
        IO.println(s2.getName()+" "+s2.getAddress()+" "+s2.getPhone());

    }
}
