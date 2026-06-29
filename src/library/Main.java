package library;

import service.BookService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BookService service =
                new BookService();

        while(true) {

            System.out.println("\n===== LIBRARY MANAGEMENT =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Delete Book");
            System.out.println("4. Exit");

            System.out.print("Choice : ");

            int choice =
                    sc.nextInt();

            sc.nextLine();

            switch(choice) {

                case 1:

                    System.out.print(
                            "Enter Title : ");
                    String title =
                            sc.nextLine();

                    System.out.print(
                            "Enter Author : ");
                    String author =
                            sc.nextLine();

                    System.out.print(
                            "Enter Quantity : ");
                    int qty =
                            sc.nextInt();

                    service.addBook(
                            title,
                            author,
                            qty);

                    break;

                case 2:

                    service.viewBooks();

                    break;

                case 3:

                    System.out.print(
                            "Enter Book ID : ");

                    int id =
                            sc.nextInt();

                    service.deleteBook(id);

                    break;

                case 4:

                    System.out.println(
                            "Thank You");
                    System.exit(0);

                default:

                    System.out.println(
                            "Invalid Choice");
            }
        }
    }
}