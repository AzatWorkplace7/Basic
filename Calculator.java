import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("First number: ");
        double a = scanner.nextDouble();
        System.out.println("Operator: ");
        String op = scanner.next();
        System.out.println("Second number: ");
        double b = scanner.nextDouble();

        if (op.equals("+")){
            System.out.println(a+b);
        }
        else if (op.equals("-")){
            System.out.println(a-b);
        }
        else if (op.equals("*")){
            System.out.println(a*b);
        }
        else if (op.equals("/")){
            if (b == 0){
                System.out.println("Error! Can not divide by 0!");
            }
            else {
                System.out.println(a / b);
            }
        }
        else {
            System.out.println("Error! Unknown operator!");
        }
    }
}
