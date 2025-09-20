import java.util.Scanner;
public class Table
{
	public static void main(String[] args)
{
	int number;
	Scanner num = new Scanner(System.in);

	System.out.println("enter the number: ");

	number = num.nextInt();

	for(int i=1;i<=10;i++)
{
	System.out.println(number + " * " + i + " = " + i*number);

}
	num.close();
}

}