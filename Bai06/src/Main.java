import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);

        try {
            int a = inp.nextInt();
            int b = inp.nextInt();
            System.out.println(a / b);
        } catch (InputMismatchException e) {
            System.out.println("Số bạn nhập không phải số nguyên");
        } catch (ArithmeticException e){
            System.out.println("b đã nhập số 0");
        } finally{
            System.out.println("Program finished");
            inp.close();
        }
    }
}
