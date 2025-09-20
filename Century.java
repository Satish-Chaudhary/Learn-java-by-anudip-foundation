import java.util.Scanner;

public class Century{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a year: ");
        int year = scanner.nextInt();
	int century = (year + 99) / 100;
        if (century <= 0) {
		
        }
	else{
	   System.out.println("The year " + year + " falls in the " + century + " century.");
}
    }
}