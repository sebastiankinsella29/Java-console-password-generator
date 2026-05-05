import java.util.Random;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        String lowercase = "abcdefghijklmnopqrstuvwxyz";
        String uppercase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String numbers = "0123456789";
        String symbols = "!@#$%^&*";

        String allCharacters = lowercase + uppercase + numbers + symbols;

        String password = "";

        while (true) { 
            System.out.println("Welcome to the password generator. Please enter your password length.");

            int passwordLength = scanner.nextInt();

            for (int i = 0; i < passwordLength; i++) {
            int index = random.nextInt(allCharacters.length());
            password += allCharacters.charAt(index);
            }

            System.out.println("Your generated password is " + password);
            System.out.println("Would you like to generate another password? Y/N");
            
            if (scanner.next().equalsIgnoreCase("Y")) {
                continue;
            }
            else if (scanner.next().equalsIgnoreCase("N")) {
                break;
            }
            else {

            }
        }
        
        scanner.close();
    }
}
