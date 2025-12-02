import java.util.Scanner;
public class EmailValidator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 System.out.print("Enter email: ");
        String email = sc.nextLine();

        boolean valid = true;

        if (!email.contains("@")) valid = false;
        if (!email.contains(".")) valid = false;
        if (Character.isDigit(email.charAt(0))) valid = false;
        if (email.contains(" ")) valid = false;

        if (valid)
            System.out.println("Valid Email");
        else
            System.out.println("Invalid Email");
    }
}
