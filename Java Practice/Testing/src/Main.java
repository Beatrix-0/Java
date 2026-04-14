import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random rand = new Random();
        long min = 1_000_000_000L;      // smallest 10-digit number
        long max = 9_999_999_999L;      // largest 10-digit number

        long number = min + ((long)(rand.nextDouble() * (max - min + 1)));
        System.out.println(number);
    }
}
