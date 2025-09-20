import java.util.Scanner;
public class Division
{
	public static void main(String[]args)
{
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter the number which not divisible by it: ");
	int num=sc.nextInt();

	System.out.print("Enter the range : ");
	int range=sc.nextInt();
	for(int i=1;i<=range;i++)
{
	if(i%num==0)
{
	System.out.print("null ");
	//continue;
}
else
{
	System.out.print(i + " ");
}
}
}
}