import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter N: ");
        int N = s.nextInt();
        System.out.print("Enter K: ");
        int K = s.nextInt();
        int i = 0;
        int p = 0;
        while (N > 0) {
            i = N % 10;
            N = N / 10;
            if ( K == i) {
                p++;
            }
        }
        System.out.print(p);
    }
}
