package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Cinema.setupSchema();
        Screening screen = new Screening();
        OutputData output = new OutputData();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n    MOVIES   ");
            System.out.println("1. Add actor");
            System.out.println("2. Add movie");
            System.out.println("3. Connect actor and movie");
            System.out.println("4. Actor list");
            System.out.println("5. Movie list");
            System.out.println("6. Show the cast");
            System.out.println("7. Remove actor");
            System.out.println("8. Remove movie");
            System.out.println("0. Back");
            System.out.print("\nChoice: ");

            int choice = sc.nextInt();
            sc.nextLine();
            if (choice == 0) break;

            switch (choice) {
                case 1:
                    System.out.print("First name of the actor "); String fn = sc.nextLine();
                    System.out.print("Last name of the actor: "); String ln = sc.nextLine();
                    screen.enrollStar(fn, ln);
                    break;
                case 2:
                    System.out.print("Movie name: "); String title = sc.nextLine();
                    System.out.print("Year of manufacture: "); int year = sc.nextInt();
                    screen.enrollFilm(title, year);
                    break;
                case 3:
                    System.out.print("Enter the actor ID: "); int aid = sc.nextInt();
                    System.out.print("Enter the movie ID: "); int fid = sc.nextInt();
                    screen.assignRole(aid, fid);
                    break;
                case 4:
                    output.displayAllStars();
                    break;
                case 5:
                    output.displayAllFilms();
                    break;
                case 6:
                    output.displayCast();
                    break;
                case 7:
                    System.out.print("Enter the actor ID to delete: ");
                    int delStarId = sc.nextInt();
                    screen.removeStar(delStarId);
                    break;
                case 8:
                    System.out.print("Enter the movie ID to delete: ");
                    int delFilmId = sc.nextInt();
                    screen.removeFilm(delFilmId);
                    break;
                default:
                    System.out.println("There is no such point!");
            }
        }
        System.out.println("Done");
        sc.close();
    }
}