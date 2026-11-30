import java.util.Scanner;

public class Average {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double sum = 0;

        System.out.println("Enter five numbers:");

        for (int i = 1; i <= 5; i++) {
            sum += sc.nextDouble();
        }

        double avg = sum / 5;

        System.out.println("Average = " + avg);
        sc.close();
    }
}