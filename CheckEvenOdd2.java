import java.util.Scanner;
public class CheckEvenOdd2
{
	public static void main(String[] args)
{
	Scanner range = new Scanner(System.in);

	System.out.println("Enter a number: ");
	int num = range.nextInt();

	for(int i=2;i<=num;i++)
{
	if(i%2==0)
	{
		System.out.println(i + " is a Even number.");

	}
	else
	{
		System.out.println(i + " is a Odd number.");

	}

}
}

}