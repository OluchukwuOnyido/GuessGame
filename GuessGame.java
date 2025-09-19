import java.util.Scanner;

public class GuessGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String guess = "";

        while (true) {
            System.out.println("Guess my name:");
            guess = scanner.nextLine();

            if (guess.equals("Emma")) {
                System.out.println("Congratulations!");
                System.out.println("You found the correct name!");
                 else if (guess.equalsIgnoreCase("stop")) {

                break;
            }
        }

        scanner.close();
    }
}
