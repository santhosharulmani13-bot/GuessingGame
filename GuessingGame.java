import java.util.Scanner;

class GuessingGame {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int c = 50;
        boolean guess = false;

        while (!guess) {
            System.out.print("Guess the number: ");
            int a = sc.nextInt();

            if (a < 1 || a > 100) {
                System.out.println("Enter the number 1 to 100");
            } else if (a == c) {
                System.out.println("your guessing is right!!!!");
                guess = true;
            } else if (a < c) {
                System.out.println("Try little higher!!");
            } else {
                System.out.println("Try little smaller!!");
            }
        }
    }
}