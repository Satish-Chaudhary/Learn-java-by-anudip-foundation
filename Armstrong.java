import java.util.Scanner;
public class Armstrong
{
	public static void main(String[] args)
{
	System.out.print("Enter the number to check armstrong number: ");
	Scanner sc = new Scanner(System.in);
	int num = sc.nextInt();
	int r,res=0,arm,s=num;
	

	while(s!=0)
	{
	r=s%10;		//3,5,1
	arm=r*r*r;	//27,125,1
	s = s/10;	//15,1,0
	res = res+arm;	//27,152,153
	}
	if(res==num)
	{
		System.out.print("Armstrong number");
	}
	else
	{
		System.out.print("Not a Armstrong number");
	}
}

}