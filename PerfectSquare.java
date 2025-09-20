import java.util.Scanner;

public class PerfectSquare{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        if (number < 0) {
            System.out.println(number + " is not perfect square.");
        } else {
            System.out.println(number + " is a perfect square.");
        }
    }

    public static boolean isPerfectSquare(int number) {
       
        int sqrt = (int) Math.sqrt(number);
        return sqrt * sqrt == number;
    }
}