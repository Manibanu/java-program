package dao;

import model.Book;
import util.DBConnection;

import java.sql.*;

public class BookDAO {

    public void addBook(Book book) {

        String sql =
                "INSERT INTO books(title,author,quantity) VALUES(?,?,?)";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getQuantity());

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Book Added Successfully");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void viewBooks() {

        String sql = "SELECT * FROM books";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            System.out.println("\nID\tTITLE\tAUTHOR\tQTY");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("book_id")
                                + "\t"
                                + rs.getString("title")
                                + "\t"
                                + rs.getString("author")
                                + "\t"
                                + rs.getInt("quantity"));
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteBook(int id) {

        String sql =
                "DELETE FROM books WHERE book_id=?";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1,id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Book Deleted");
            else
                System.out.println("Book Not Found");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}