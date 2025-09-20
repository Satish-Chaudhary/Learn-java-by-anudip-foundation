import java.util.Scanner;
public class StringComparision {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str1 = sc.next();
        String str2 = sc.next();

        if(str1 != str2){
            System.out.println("False");
        }
        else{
            System.out.println("True");
        }
        
    }
}
