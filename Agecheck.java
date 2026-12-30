import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int age  = scanner.nextInt();
        if (age < 0){
            System.out.println("Error! Incorrect age");
        }
        else if ( age >= 18 && age <= 59){
            System.out.println("Mature");
        }
        else if (age >= 60){
            System.out.println("Old");
        }
        else if (age < 18){
            System.out.println("Under 18");
        }

    }
}
