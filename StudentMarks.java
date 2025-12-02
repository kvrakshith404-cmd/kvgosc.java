import java.util.Scanner;

public class StudentMarks {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = input.nextInt();

        int marks[] = new int[n];

        // Input marks
        System.out.println("Enter marks:");
        for (int i = 0; i < n; i++) {
            marks[i] = input.nextInt();
        }

        int highest = marks[0];
        int lowest = marks[0];
        int pass = 0, fail = 0;
        int sum = 0;

        for (int m : marks) {
            if (m > highest) highest = m;
            if (m < lowest) lowest = m;

            if (m >= 35) pass++;
            else fail++;

            sum += m;
        }

        double avg = (double) sum / n;

        System.out.println("Highest Mark: " + highest);
        System.out.println("Lowest Mark: " + lowest);
        System.out.println("Average: " + avg);
        System.out.println("Pass Count: " + pass);
        System.out.println("Fail Count: " + fail);
    }
}
