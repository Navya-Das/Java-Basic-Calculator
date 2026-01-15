import java.util.Scanner;

public class Calculator {


		    // addition method
		    public static double add(double a, double b) {
		        return a + b;
		    }

		    // subtraction method
		    public static double subtract(double a, double b) {
		        return a - b;
		    }

		    //  multiplication method
		    public static double multiply(double a, double b) {
		        return a * b;
		    }

		    //   division methodwith zero check
		    public static double divide(double a, double b) {
		        if (b == 0) {
		            System.out.println("Error: Can't divide by zero!");
		            return Double.NaN; 
		        }
		        return a / b;
		    }

		    public static void main(String[] args) {
		        Scanner scanner = new Scanner(System.in);

		        System.out.println(" BASIC CALCULATOR ");
	       
		        System.out.print("Enter first number: ");
		        double num1 = scanner.nextDouble();

		        System.out.print("Enter second number: ");
		        double num2 = scanner.nextDouble();
		        
		        System.out.print("Enter operation (+, -, *, /): ");
		        char operation = scanner.next().charAt(0);

		        double result = 0;

		        // Perform operation based on user input
		        switch (operation) {
		            case '+':
		                result = add(num1, num2);
		                break;
		            case '-':
		                result = subtract(num1, num2);
		                break;
		            case '*':
		                result = multiply(num1, num2);
		                break;
		            case '/':
		                result = divide(num1, num2);
		                break;
		            default:
		                System.out.println("Invalid operation!");
		                return;
		        }

		        // Display result
		        System.out.println("Result: " + result);

		        scanner.close();
		    }

	}


