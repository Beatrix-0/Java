import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;
import java.util.Scanner;

import static java.lang.Long.sum;

public class Main {
    public static void main(String[] args) {

         // ENUM //

//        Gender s = Gender.MALE;
//        switch (s){
//            case MALE :
//                System.out.println("Male");
//                break;
//            case FEMALE :
//                System.out.println("Female");
//                break;
//            default:
//                System.out.println("Select Corret Gender");
//        }


        // DATE OF BIRTH //

//        LocalDate date = LocalDate.of(2009 , 8 , 14);
//        System.out.println(date.getDayOfWeek());
//        LocalDate date1 = LocalDate.of(2009 , Month.APRIL , 14);
//        System.out.println(LocalDate.now());
//
//        LocalTime time = LocalTime.of(5 , 45 , 9);
//        System.out.println(LocalTime.now());
//
//        LocalDateTime ltime = LocalDateTime.of(2009 , 8 , 15 , 5 , 58);
//        System.out.println(LocalDateTime.now());


        // LEMDA EXPRESSION //

        List<Student> tmpData = new ArrayList<>();
        tmpData.add(new Student( "Siam" , 3.1));
        tmpData.add(new Student( "Fahim" , 3.9));
        tmpData.add(new Student( "Juton" , 3.8));
        tmpData.add(new Student( "Abul" , 2.78));
        tmpData.add(new Student( "Kabul Hasan" , 2.0));

        // Without Filter
        double cnt = tmpData.stream().map(Student :: getCgp).count();
        double sumVal = tmpData.stream().mapToDouble(Student :: getCgp).sum();
        System.out.println(cnt + " " + sumVal);

        // With Filter
        double sum1 = tmpData.stream().filter(s->s.getName().equals("Siam")).mapToDouble(Student :: getCgp).sum();
        double sum2 = tmpData.stream().filter(s->s.getName().endsWith("Hasan")).map(Student::getCgp).count();
        System.out.println(sum1);
        System.out.println(sum2);

        // Avarage
        OptionalDouble chk  = tmpData.stream().mapToDouble(Student::getCgp).average();
        if ( chk.isPresent() ){
            Double avg = chk.getAsDouble();
            System.out.println(avg);
        }
    }
}