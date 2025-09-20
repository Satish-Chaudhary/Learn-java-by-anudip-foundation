import java.util.Scanner;
public class RangeOfPrimeNumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int i,j,startNum,endNum;

        System.out.println("Enter the range to check Prime number from: ");
        startNum = sc.nextInt();

        System.out.println("Enter the range to check Prime number till: ");        
        endNum = sc.nextInt();

        for ( i = startNum; i <endNum; i++) {
            for ( j = 2; j <endNum; j++) {
                if (i%j==0) {
                    break;
                }
            }
            if (j==i) {
                System.out.println(j);
            }
        }
    }
}
