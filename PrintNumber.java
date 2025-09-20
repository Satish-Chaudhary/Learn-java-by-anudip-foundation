import java.util.Scanner;
public class PrintNumber
{
	public static void main(String[] args)
{
	int number;
	Scanner num = new Scanner(System.in);

	System.out.println("enter the number: ");

	number = num.nextInt();

	for(int i=1;i<=number;i++)
{
	System.out.println(i);

}
	num.close();
}

}