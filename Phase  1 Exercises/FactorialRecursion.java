import java.util.Scanner;
public class FactorialRecursion 
{
    public static long factorial(int n) 
    {
        if (n == 0 || n == 1) 
        {
            return 1;
        }
        return n * factorial(n - 1); 
    }
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("ENTER A NUMBER: ");
        int number = scanner.nextInt();
        if (number < 0) 
        {
            System.out.println("FACTORIAL NOT DEFINED OR NEGATIVE NUMBER ");
        } else
        {
            long result = factorial(number);
            System.out.println("FACTORIAL OF " + number + " IS: " + result);
        }
        scanner.close();
    }
}