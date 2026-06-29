package service;

import dao.BookDAO;
import model.Book;

public class BookService {

    private final BookDAO dao =
            new BookDAO();

    public void addBook(String title,
                        String author,
                        int quantity) {

        if(title.isBlank()
                || author.isBlank()
                || quantity <= 0) {

            System.out.println(
                    "Invalid Input");
            return;
        }

        dao.addBook(
                new Book(
                        title,
                        author,
                        quantity
                )
        );
    }

    public void viewBooks() {
        dao.viewBooks();
    }

    public void deleteBook(int id) {
        dao.deleteBook(id);
    }
}