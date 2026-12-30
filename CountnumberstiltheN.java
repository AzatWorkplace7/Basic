import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double N = scanner.nextDouble();
        double sum = 0;
        for (double i = 0; i <= N; i++){
            sum = sum + i;
        }
        System.out.println(sum);
    }
}
