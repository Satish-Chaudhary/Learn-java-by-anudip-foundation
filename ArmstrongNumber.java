import java.util.Scanner;

public class ArmstrongNumber{
	public static void main(String[]args){
	
	Scanner sc =new Scanner(System.in);
	System.out.println("Enter a number: ");
	int num = sc.nextInt();

	int temp = num,sum = 0, digit = 0;

	while(temp!=0){
	digit++;
	temp /= 10;
}
	temp = num;

	while(temp != 0){
	int number = temp % 10;
	sum += Math.pow(number,digit);
	temp/=10;
}
	if(sum == num){
	System.out.println(num +" is an Armstrong number.");
}
	else{
	System.out.println(num +" is not an Armstrong number.");

}
}
}