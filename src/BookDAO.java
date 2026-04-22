import java.sql.*;
import java.util.*;

public class BookDAO {
    public void addBook(String isbn, String title, String author) throws Exception {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "INSERT INTO books(isbn, title, author) VALUES(?, ?, ?)")) {
            ps.setString(1, isbn);
            ps.setString(2, title);
            ps.setString(3, author);
            ps.executeUpdate();
        }
    }

    public List<String[]> getAllBooks() throws Exception {
        List<String[]> books = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM books")) {
            while (rs.next()) {
                books.add(new String[]{
                    rs.getString("id"),
                    rs.getString("isbn"),
                    rs.getString("title"),
                    rs.getString("author")
                });
            }
        }
        return books;
    }
}
