import java.util.Scanner;

public class LEVEL2 {

    // Method to find factors and return array
    public static int[] findFactors(int number) {
        int count = 0;

        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                count++;
            }
        }

        int[] factors = new int[count];
        int index = 0;

        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                factors[index] = i;
                index++;
            }
        }

        return factors;
    }

    // Method to find sum of factors
    public static int sumFactors(int[] factors) {
        int sum = 0;

        for (int i = 0; i < factors.length; i++) {
            sum += factors[i];
        }

        return sum;
    }

    // Method to find product of factors
    public static long productFactors(int[] factors) {
        long product = 1;

        for (int i = 0; i < factors.length; i++) {
            product *= factors[i];
        }

        return product;
    }

    // Method to find sum of squares of factors
    public static double sumSquareFactors(int[] factors) {
        double sum = 0;

        for (int i = 0; i < factors.length; i++) {
            sum += Math.pow(factors[i], 2);
        }

        return sum;
    }

    // Recursive method for sum of natural numbers
    public static int recursiveSum(int n) {
        if (n == 1) {
            return 1;
        }
        return n + recursiveSum(n - 1);
    }

    // Formula method
    public static int formulaSum(int n) {
        return n * (n + 1) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Q1
        System.out.println("Q1 Factors of a Number");

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int[] factors = findFactors(number);

        System.out.print("Factors are: ");
        for (int i = 0; i < factors.length; i++) {
            System.out.print(factors[i] + " ");
        }

        System.out.println("\nSum of factors = " + sumFactors(factors));
        System.out.println("Product of factors = " + productFactors(factors));
        System.out.println("Sum of square of factors = " + sumSquareFactors(factors));

        // Q2
        System.out.println("\nQ2 Sum of Natural Numbers");

        System.out.print("Enter a natural number: ");
        int n = sc.nextInt();

        if (n > 0) {
            int recursiveResult = recursiveSum(n);
            int formulaResult = formulaSum(n);

            System.out.println("Sum using recursion = " + recursiveResult);
            System.out.println("Sum using formula = " + formulaResult);

            if (recursiveResult == formulaResult) {
                System.out.println("Both results are correct and equal.");
            } else {
                System.out.println("Results are not equal.");
            }
        } else {
            System.out.println("Invalid input. Enter a natural number.");
        }

        sc.close();
    }
}