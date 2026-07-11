import java.util.*;

public class EscapeRoomGame {

    static Scanner sc = new Scanner(System.in);
    static int lives = 3;

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("      WELCOME TO ESCAPE ROOM");
        System.out.println("================================");

        while (true) {
            System.out.println("\n1. Start Game");
            System.out.println("2. Exit");
            System.out.print("Enter Choice: ");

            try {
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        startGame();
                        return;
                    case 2:
                        System.out.println("Thank You!");
                        return;
                    default:
                        System.out.println("Invalid Choice!");
                }

            } catch (InputMismatchException e) {
                System.out.println("Enter Numbers Only!");
                sc.next();
            }
        }
    }

    static void startGame() {

        if (!room1()) return;
        if (!room2()) return;
        if (!room3()) return;
        if (!room4()) return;

        System.out.println("\n************************");
        System.out.println("EXIT DOOR OPENED");
        System.out.println("YOU ESCAPED!");
        System.out.println("CONGRATULATIONS!");
        System.out.println("************************");
    }

    static boolean room1() {

        Random r = new Random();
        int number = r.nextInt(10) + 1;

        System.out.println("\n========== ROOM 1 ==========");
        System.out.println("Guess Number (1-10)");

        while (lives > 0) {

            try {
                System.out.print("Enter Guess: ");
                int guess = sc.nextInt();

                if (guess == number) {
                    System.out.println("Correct! Door Opened.");
                    return true;
                } else {
                    lives--;
                    System.out.println("Wrong!");
                    System.out.println("Lives Left: " + lives);
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid Input!");
                sc.next();
            }
        }

        gameOver();
        return false;
    }

    static boolean room2() {

        int arr[] = {10, 20, 30, 40, 50};

        System.out.println("\n========== ROOM 2 ==========");
        System.out.println("Array = {10,20,30,40,50}");
        System.out.print("What is the value at index 3? ");

        while (lives > 0) {

            try {

                int ans = sc.nextInt();

                if (ans == arr[3]) {
                    System.out.println("Correct! Door Opened.");
                    return true;
                } else {
                    lives--;
                    System.out.println("Wrong!");
                    System.out.println("Lives Left: " + lives);
                }

            } catch (InputMismatchException e) {
                System.out.println("Enter Integer Only!");
                sc.next();
            }
        }

        gameOver();
        return false;
    }

    static boolean room3() {

        System.out.println("\n========== ROOM 3 ==========");
        System.out.print("Reverse the word JAVA: ");

        while (lives > 0) {

            String s = sc.next();

            if (s.equalsIgnoreCase("AVAJ")) {
                System.out.println("Correct! Door Opened.");
                return true;
            } else {
                lives--;
                System.out.println("Wrong!");
                System.out.println("Lives Left: " + lives);
            }
        }

        gameOver();
        return false;
    }

    static boolean room4() {

        System.out.println("\n========== ROOM 4 ==========");
        System.out.println("Which keyword is used to create an object?");
        System.out.println("1. class");
        System.out.println("2. new");
        System.out.println("3. static");
        System.out.println("4. public");

        while (lives > 0) {

            try {

                System.out.print("Enter Answer: ");
                int ans = sc.nextInt();

                if (ans == 2) {
                    System.out.println("Correct! Final Door Opened.");
                    return true;
                } else {
                    lives--;
                    System.out.println("Wrong!");
                    System.out.println("Lives Left: " + lives);
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid Input!");
                sc.next();
            }
        }

        gameOver();
        return false;
    }

    static void gameOver() {
        System.out.println("\n************************");
        System.out.println("GAME OVER");
        System.out.println("You Lost All Lives!");
        System.out.println("************************");
    }
}