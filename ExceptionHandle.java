public class ExceptionHandle {
    public static void main(String[] args) {
        
        try {
            int num1 = 5;
            int num2 = 0;
            int c = num1/num2;
            System.out.println("Divion of two number: "+c);
        } catch (ArithmeticException e) {
            // TODO: handle exception
            System.out.println("Cann't divisible by zero. ");

        }
    }
}
