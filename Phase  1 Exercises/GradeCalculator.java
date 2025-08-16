import java.util.Scanner;
public class GradeCalculator 
{
    public static String calculateGrade(double percentage) 
    {
        if (percentage >= 90) 
        {
            return "A+";
        } else if (percentage >= 80) 
        {
            return "A";
        } else if (percentage >= 70) 
        {
            return "B";
        } else if (percentage >= 60) 
        {
            return "C";
        } else if (percentage >= 50)
        {
            return "D";
        } else {
            return "F";
        }
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Student Grade Calculator\n");
        System.out.print("Enter student name: ");
        String name = sc.nextLine();
        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();
        double[] marks = new double[n];
        double total = 0;
        for (int i = 0; i < n; i++) 
        {
            System.out.print("Enter marks for subject " + (i + 1) + ": ");
            marks[i] = sc.nextDouble();
            total += marks[i];
        }
        double percentage = total / n;
        String grade = calculateGrade(percentage);
        System.out.println("\n--- RESULT ---");
        System.out.println("Student: " + name);
        System.out.println("Total Marks: " + total);
        System.out.printf("Percentage: %.2f%%\n", percentage);
        System.out.println("Grade: " + grade);
        sc.close();
    }
}
