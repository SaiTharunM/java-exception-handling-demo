import java.util.Scanner;

public class ExceptionDemo {

    static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above.");
        }
        System.out.println("Access Granted!");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Age: ");
            int age = sc.nextInt();

            checkAge(age);   // Custom Exception Call

            int result = 10 / 2;  // Runtime Example
            System.out.println("Division Result: " + result);

        } catch (InvalidAgeException e) {
            System.out.println("Custom Error: " + e.getMessage());

        } catch (ArithmeticException e) {
            System.out.println("Math Error: Cannot divide by zero.");

        } catch (Exception e) {
            System.out.println("General Error Occurred.");

        } finally {
            System.out.println("Program Ended. Resources Cleaned.");
            sc.close();
        }
    }
}
