import java.util.Scanner;
public class UserInput
{
	public static void main(String[] args)
{
	int number;
	Scanner num = new Scanner(System.in);

	System.out.println("enter the number: ");

	int number = num.nextInt();

	System.out.println("You entered number: " + number);


	num.close();
}

}