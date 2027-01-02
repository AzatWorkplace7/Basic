import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int[] numbers = {5, 18, 42, 9, 31, 42, 27};
        int max = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max2 = max;
                max = numbers[i];
            }
            if (numbers[i] < max && numbers[i] > max2) {
                max2 = numbers[i];
            }
        }
        System.out.print(max2);
    }
}
