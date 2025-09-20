import java.util.Scanner;
public class ReverseTable
{
	public static void main(String[] args)
{
	int number;
	Scanner num = new Scanner(System.in);

	System.out.println("enter the number: ");

	number = num.nextInt();

	for(int i=10;i>=1;i--)
{
	System.out.println(number + " * " + i + " = " + i*number);

}
	num.close();
}

}