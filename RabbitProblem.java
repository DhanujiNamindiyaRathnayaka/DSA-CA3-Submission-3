
import java.util.Scanner;

public class RabbitProblem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int first = 1;
        int second = 1;
        int next;

        System.out.print("Enter number of months: ");
        int months = input.nextInt();

        if (months <= 0) {
            System.out.println("Please enter a valid month.");
        } else if (months == 1 || months == 2) {
            System.out.println("Number of rabbit pairs: 1");
        } else {

            for (int i = 3; i <= months; i++) {

                next = first + second;

                first = second;
                second = next;
            }

            System.out.println("Number of rabbit pairs: " + second);
        }

        input.close();
    }
}

