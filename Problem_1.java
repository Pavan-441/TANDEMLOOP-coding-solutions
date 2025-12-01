import java.util.Scanner;

public class Problem_1 {
    double a;
    double b;
    String operation;

    public Problem_1(double a, double b, String operation) {
        this.a = a;
        this.b = b;
        this.operation = operation;
    }

    public double calculate() {
        switch (operation.toLowerCase()) {
            case "add":
                return a + b;
            case "subtract":
                return a - b;
            case "multiply":
                return a * b;
            case "divide":
                if (b != 0)
                    return a / b;
                else
                    throw new ArithmeticException("Cannot divide by zero");
            default:
                throw new IllegalArgumentException("Invalid operation");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a value : ");
        double a = sc.nextDouble();
        System.out.println("Enter b value : ");
        double b = sc.nextDouble();
        System.out.println("Enter operation : ");
        String s = sc.next();
        Problem_1 calc = new Problem_1(a, b, s);
        sc.close();
        System.out.println("Result : " + calc.calculate());
    }

}
