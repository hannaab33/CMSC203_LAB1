package cmsc203;

import java.util.Scanner;

public class MovieDriver_Task2 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        String answer = "";

        do {

            Movie m = new Movie();

            System.out.print("Enter the title of a movie: ");
            m.setTitle(input.nextLine());

            System.out.print("Enter the movie's rating: ");
            m.setRating(input.nextLine());

            System.out.print("Enter the number of tickets sold at a theater: ");
            m.setSoldTickets(input.nextInt());

            System.out.println();
            System.out.println("Movie Information:");
            System.out.println(m);

            input.nextLine();  // clear leftover newline

            System.out.print("\nDo you want to enter another movie? (yes/no): ");
            answer = input.nextLine();

        } while (answer.equalsIgnoreCase("yes"));

        input.close();
    }
}