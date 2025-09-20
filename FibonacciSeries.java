import java.util.Scanner;
public class FibonacciSeries{

	public static void main(String[]args){
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter the number of terms: ");
	int num = sc.nextInt();

	int f=0, s=1;
	System.out.print("Fabonacci Series: "+f+" "+s);
	for(int i=2;i<num;i++){
	int next = f+s;
	System.out.print(" "+ next);
	f=s;
	s=next;

} 

}
}