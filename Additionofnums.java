import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int N = s.nextInt();
        int i = 0;
        int sum = 0;
        while (N > 0) {
            i = N % 10;
            sum = sum + i;
            N = N / 10;

        }
        System.out.println(sum);
    }
} ебать я это сделал ахахахаха
