
import java.util.Scanner;



public class Calculator {


    public double add(double fr,double sn)
    {
        return fr+sn;
    }
    public double sub(double fr,double sn)
    {
        return fr-sn;
    }
    public double mul(double fr,double sn)
    {
        return fr+sn;
    }
    public double div(double fr,double sn)
    {
        return fr+sn;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double num1 = sc.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");
        char op = sc.next().charAt(0);
        double num2 = sc.nextDouble();

        double result;

        switch (op) {
            case '+':
                result = add(num1,num2);
                System.out.println("Result = " + result);
                break;

            case '-':
                result = sub(num1,num2);
                System.out.println("Result = " + result);
                break;

            case '*':
                result = mul(num1,num2);
                System.out.println("Result = " + result);
                break;

            case '/':
                if (num2 != 0) {
                    result = div(num1,num2);;
                    System.out.println("Result = " + result);
                } else {
                    System.out.println("Error: Cannot divide by zero!");
                }
                break;

            default:
                System.out.println("Invalid operator!");
        }

        sc.close();
    }
}
