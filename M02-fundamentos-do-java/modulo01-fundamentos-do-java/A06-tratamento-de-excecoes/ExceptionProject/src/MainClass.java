import java.util.InputMismatchException;
import java.util.Scanner;

public class MainClass {

    static void main() throws MyException {
//        try {
            Produto p = new Produto();
            p.setId(0);
            p.setNome(null);
            p.setPreco(10);
            IO.println(p);
//        } catch (MyException e) {
//            IO.println("Erro = " + e.getMessage());
//        }

//        try (Scanner scanner = new Scanner(System.in)) {
//            int a,b,r;
//            IO.println("Digita a: ");
//            a = Integer.parseInt(scanner.nextLine());
//            IO.println("Digita b: ");
//            b = scanner.nextInt();
//            r= a/b;
//            IO.println("Valor de = " + r);
//        } catch (ArithmeticException e) {
//            IO.println("Erro - Divisão por zero!");
//        } catch (InputMismatchException | NumberFormatException e) { // multicatch
//            IO.println("Erro - Você deveria digitar números inteiros!");
//        } catch (Exception e) {
//            IO.println(e.getClass().getName());
//            IO.println("Erro!");
//        }
    }
}
