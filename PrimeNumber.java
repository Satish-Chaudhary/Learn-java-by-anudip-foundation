import java.util.Scanner;

public class PrimeNumber {
	public static void main(String[] args) {
		System.out.print("Enter the number to check number Prime or not: ");
		Scanner sc = new Scanner(System.in);
		int primeNum = sc.nextInt();

		for (int i = 2; i <= primeNum; i++) {
			if (primeNum % i == 0) {
				if (i == primeNum) {
					System.out.println(primeNum + " is a prime number.");
					break;  
				}
				System.out.println(primeNum + " is not a prime number.");
				break;
			}
		}

	}

}