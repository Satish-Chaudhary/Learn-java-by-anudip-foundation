import java.util.Scanner;

public class NaturalNumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number to check number natural or not.");
        int num = sc.nextInt();
    
        if(num<=0)
        {
            System.out.println(num + " is not a Natural Number.");
        }else
        {
            System.out.println(num + " is a Natural Number.");
        }
    }
}

