<%!
    private String esc(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
%>
<html>
<body>
    <h2>Add a Book</h2>
    <% String error = (String) request.getAttribute("error");
       if (error != null) { %>
        <p style="color:red;"><%= esc(error) %></p>
    <% } %>
    <form action="add" method="post">
        ISBN:   <input type="text" name="isbn"   value="<%= esc((String) request.getAttribute("isbn"))   %>"><br>
        Title:  <input type="text" name="title"  value="<%= esc((String) request.getAttribute("title"))  %>"><br>
        Author: <input type="text" name="author" value="<%= esc((String) request.getAttribute("author")) %>"><br>
        <input type="submit" value="Add Book">
    </form>
    <a href="books">View all books</a>
</body>
</html>
