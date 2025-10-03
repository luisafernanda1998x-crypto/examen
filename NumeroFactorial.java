
    import java.math.BigInteger;
import java.util.Scanner;

public class NumeroFactorial {
    public static BigInteger factorial(int n) {

        if (n == 0) {
            return BigInteger.ONE;
        } 
        return BigInteger.valueOf(n).multiply(factorial(n - 1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("--- Programa Calculador de Factorial ---");
        System.out.println("Factorial de 5: " + factorial(5));
        System.out.println("Factorial de 10: " + factorial(10));
        System.out.println("Factorial de 20: " + factorial(20));
        System.out.println("Factorial de 100: " + factorial(100));
        System.out.print("\nIngrese un número N para calcular su factorial (N!): ");
        if (sc.hasNextInt()) {
            int num = sc.nextInt();
            
            if (num < 0) {
                System.out.println("El factorial no está definido para números negativos.");
            } else {
                System.out.println("Factorial de " + num + ": " + factorial(num));
            }
        } else {
            System.out.println("Entrada inválida. Debe ingresar un número entero.");
        }
        sc.close();
    }
}
