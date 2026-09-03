import java.util.Scanner;

public class Wishlist {
    int count = 0;
    String[] movieStrings = new String[1000];
    Scanner sc = new Scanner(System.in);

    public void addMovie() {
        System.out.println("Enter the name of movie:");
        String movieName = sc.nextLine();
        movieStrings[count] = movieName;
        count++;
        System.out.println("Movie added successfully");
    }

    public void display() {
        if (count == 0) {
            System.out.println("Wishlist is empty.");
        } else {
            System.out.println("Your Wishlist:");
            for (int i = 0; i < count; i++) {
                System.out.println((i + 1) + ". " + movieStrings[i]);
            }
        }
    }
}

class MyMovie {
    public static void main(String[] args) {
        Wishlist ab = new Wishlist();
        Scanner mx = new Scanner(System.in);
        int choice;

        // Loop until user chooses to exit
        while (true) {
            System.out.println("\n---- MENU ----");
            System.out.println("1. Add a new movie");
            System.out.println("2. Display wishlist");
            System.out.println("3. Exit");
            System.out.print("Make your choice: ");

            choice = mx.nextInt();
            mx.nextLine(); // consume newline

            if (choice == 1) {
                ab.addMovie();
            } else if (choice == 2) {
                ab.display();
            } else if (choice == 3) {
                System.out.println("Exiting program...");
                break;
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
