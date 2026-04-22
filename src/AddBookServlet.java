import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
public class AddBookServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/addBook.jsp").forward(req, resp);
    }
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String isbn   = req.getParameter("isbn");
        String title  = req.getParameter("title");
        String author = req.getParameter("author");
        if (isbn == null || isbn.trim().isEmpty()
                || title == null || title.trim().isEmpty()
                || author == null || author.trim().isEmpty()) {
            req.setAttribute("error", "All fields are required.");
            req.setAttribute("isbn", isbn);
            req.setAttribute("title", title);
            req.setAttribute("author", author);
            req.getRequestDispatcher("/addBook.jsp").forward(req, resp);
            return;
        }
        try {
            new BookDAO().addBook(isbn.trim(), title.trim(), author.trim());
            resp.sendRedirect(req.getContextPath() + "/books");
        } catch (Exception e) {
            req.setAttribute("error", "Failed to add book: " + e.getMessage());
            req.setAttribute("isbn", isbn);
            req.setAttribute("title", title);
            req.setAttribute("author", author);
            req.getRequestDispatcher("/addBook.jsp").forward(req, resp);
        }
    }
}
