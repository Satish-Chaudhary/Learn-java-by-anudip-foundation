import java.util.Scanner;
public class Reverse
{
	public static void main(String[] args)
{
	System.out.print("Enter the number to Reverse: ");
	Scanner sc = new Scanner(System.in);
	double  num = sc.nextInt();
	double reverse = 0;
	System.out.println("Original number: " + num);
	while(num!=0)
	{
	double digit =num%10;		//3,5,1
	reverse = reverse*10+digit;	//15,1,0
	num=num/10;
	}
	
	System.out.print("Reverse Number: "+reverse);	
}

}