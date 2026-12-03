import java.util.Scanner;

public class PasswordGame{
    public static void main(String[] args){

        // Scanner allows the program to receive input typed by the user
        Scanner scanner= new Scanner(System.in);

        System.out.println("Welcome to Your Password Encrypter!");
        System.out.print("Please Enter your email in this format (firstname.lastname@gmail.com)");

        // nextLine() reads the user's entire email and stores it in a String variable
        String email= scanner.nextLine();

        // indexOf() finds the position of a specific character in the email
        int period= email.indexOf(".");
        int at= email.indexOf("@");

        // Password 1
        // substring() extracts specific characters from a String using index positions
        String firstname= email.substring(0,period);
        String lastname= email.substring(period + 1, at);

        // The + operator combines multiple Strings together (String concatenation)
        String Password1 = lastname + "_" + firstname;

        // Password 2
        // substring() extracts the first character of the first name
        String firstintial= firstname.substring(0,1);
        String Password2= firstintial + lastname;

        // Password 3
        // Math.random() generates a random decimal number between 0 and 1
        // (int) converts the decimal into a whole number (type casting)
        int randomfirst= (int) (Math.random() * firstname.length());
        int randomlast= (int) (Math.random() * (lastname.length() - 2));

        // length() finds the total number of characters in a String
        // The random positions are used to extract different parts of each name
        String Password3= firstname.substring(randomfirst, randomfirst + 1) + "_" + lastname.substring(randomlast, randomlast + 3);

        // Display the three generated passwords for the user to choose from
        System.out.println("Basic Password:" + Password1);
        System.out.println("Medium Password:" + Password2);
        System.out.println("Complex Password:" + Password3);

        System.out.println("Pick 1, 2, or 3:");
        int choice = scanner.nextInt();

        // if and else-if statements use conditions to determine which section of code runs
        if (choice == 1) {
            System.out.println("Choice is 1 (basic) Keep? (yes/no)");

            // A nested if statement checks the user's answer inside the first if statement
            // toLowerCase() makes the input lowercase, while equals() compares two Strings
            if (scanner.next().toLowerCase().equals("yes")) {
                System.out.println("Kept the basic password: " + Password1);
            } else {
                System.out.println("Decided to skip the basic password: " + Password1);
            }

        } else if (choice == 2) {
            System.out.println("Choice is 2 (medium)  Keep? (yes/no)");

            // Checks whether the user entered yes and decides which message to display
            if (scanner.next().toLowerCase().equals("yes")) {
                System.out.println("Kept the medium password: " + Password2);
            } else {
                System.out.println("Decided to skip the medium password: " + Password2);
            }

        } else if (choice == 3) {
            System.out.println("Choice is 3 (complex)  Keep? (yes/no)");

            // This checks whether the user entered yes and decides which message to display
            if (scanner.next().toLowerCase().equals("yes")) {
                System.out.println("Kept the complex password: " + Password3);
            } else {
                System.out.println(" Decided to skip the complex password: " + Password3);
            }

        // else runs when none of the previous conditions are true
        } else {
            System.out.println("Not a valid choice!");
        }

        // close() closes the Scanner after the program has finished receiving input
        scanner.close();

    }
}