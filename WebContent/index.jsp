<%@ page import="java.util.List" %>
<%!
    private String esc(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
%>
<html>
<body>
    <h2>All Books</h2>
    <% String dbError = (String) request.getAttribute("dbError");
       if (dbError != null) { %>
        <p style="color:red;">Error: <%= esc(dbError) %></p>
    <% } else {
        List<String[]> books = (List<String[]>) request.getAttribute("books");
        if (books == null || books.isEmpty()) { %>
            <p>No books found.</p>
    <%  } else { %>
        <table border="1">
            <tr><th>ID</th><th>ISBN</th><th>Title</th><th>Author</th></tr>
            <% for (String[] b : books) { %>
            <tr>
                <td><%= esc(b[0]) %></td>
                <td><%= esc(b[1]) %></td>
                <td><%= esc(b[2]) %></td>
                <td><%= esc(b[3]) %></td>
            </tr>
            <% } %>
        </table>
    <% } } %>
    <br><a href="add">Add a new book</a>
</body>
</html>
