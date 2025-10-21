import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random rng = new Random();

        System.out.println("Welcome to Craps!");
        boolean keepPlaying = true;
        while (keepPlaying) {
            System.out.print("Come-out roll - roll now? (y/n): ");
            String start = in.nextLine().trim().toLowerCase();
            boolean roundCancelled = false;

            if (start.equals("y") || start.equals("yes")) {
                int sum = (rng.nextInt(6) + 1) + (rng.nextInt(6) + 1);
                System.out.println("You rolled: " + sum);

                if (sum == 2 || sum == 3 || sum == 12) {
                    System.out.println("Craps! You crapped out and lose.");
                } else if (sum == 7 || sum == 11) {
                    System.out.println("Natural! You win.");
                } else {
                    int point = sum;
                    System.out.println("Point is set to " + point + ". Roll until you hit the point (win) or roll a 7 (lose).");
                    boolean roundActive = true;
                    while (roundActive) {
                        System.out.print("Roll again? (y/n): ");
                        String resp = in.nextLine().trim().toLowerCase();
                        if (!(resp.equals("y") || resp.equals("yes"))) {
                            System.out.println("Round cancelled.");
                            roundCancelled = true;
                            roundActive = false;
                        } else {
                            sum = (rng.nextInt(6) + 1) + (rng.nextInt(6) + 1);
                            System.out.println("You rolled: " + sum);
                            if (sum == point) {
                                System.out.println("You made the point! You win.");
                                roundActive = false;
                            } else if (sum == 7) {
                                System.out.println("Seven out! You lose.");
                                roundActive = false;
                            }
                        }
                    }
                }
            } else {
                System.out.println("Round cancelled.");
                roundCancelled = true;
            }

            System.out.print("Play again? (y/n): ");
            String ans = in.nextLine().trim().toLowerCase();
            keepPlaying = ans.equals("y") || ans.equals("yes");
        }

        System.out.println("Thanks for playing.");
        in.close();
    }
}