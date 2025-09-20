import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the year to check is leap year or not: ");
        int leapYear = sc.nextInt();

        if (leapYear % 4 == 0 && leapYear % 100 != 0) {
            if (leapYear % 400 == 0) {

                System.out.println(leapYear + " is a leap year.");
            }
        } else {
            System.out.println(leapYear + " is not a leap year.");
        }
    }
}