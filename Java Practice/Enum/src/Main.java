import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Gender gender = Gender.MALE;
        if ( gender.equals(Gender.MALE) ){
           System.out.println("Male");
        }
        else {
            System.out.println("Female");
        }

        LocalDate birthday = LocalDate.of(2001 , 5 , 9);
        LocalDate birthdaya = LocalDate.of(2001 , Month.AUGUST , 9);
        LocalDate birthdayb = LocalDate.now();
        System.out.println(birthday);

        List< Student > students = new ArrayList<>();
        students.add( new Student(1 , "Siam" , 3.0));
        students.add( new Student(2 , "Juton" , 3.4));
        students.add( new Student(3 , "Fahim" , 2.0));

        long  cnt = students.stream().map(Student :: getCgp).count();
        double X = students.stream().mapToDouble(Student :: getCgp).sum();
        double y = students.stream().filter(s-> s.getName().endsWith("Vai")).mapToDouble(Student :: getCgp).sum();
    }
}