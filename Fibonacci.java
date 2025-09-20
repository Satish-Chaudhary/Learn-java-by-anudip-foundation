import java.util.Scanner;
public class Fibonacci
{

	public static void main(String[] args)
{
	System.out.print("Enter the number to print fibonacci series: ");
	Scanner sc = new Scanner(System.in);
	int num = sc.nextInt();
	
	int x=0,y=1;
	int z=x+y;

	System.out.print(x + " " + y);

	for(int i=1;i<=num;i++)
{
	z=x+y;
	x=y;
	y=z;

	System.out.print(" "+z);

}
	
}

}