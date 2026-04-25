import java.util.Scanner;

public class FibonacciRekursif {

    //fungsi rekursif
    static int fib(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan n: ");
        int n = input.nextInt();

        System.out.print("Deret Fibonacci: ");
        for (int i = 0; i <= n; i++) {
            System.out.print(fib(i) + " ");
        }
        input.close();
    }
 
}