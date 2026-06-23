import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/Loginuser"})
public class Loginuser extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            String action = request.getParameter("action");
            
            try {
                Class.forName("com.mysql.jdbc.Driver");
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/airlines_db", "root", "");
                Statement st = con.createStatement();
                
                String username = request.getParameter("username");
                String password = request.getParameter("password");
                String email = request.getParameter("email");
                
              

                if ("insert".equals(action)) {
    // Insert a new record
    String insertSql = "INSERT INTO users (username, password, email) VALUES (?, ?, ?)";
    PreparedStatement insertStatement = con.prepareStatement(insertSql);
    insertStatement.setString(1, username);
    insertStatement.setString(2, password);
    insertStatement.setString(3, email);
   
    insertStatement.executeUpdate();
    insertStatement.close();
    out.println("<h1>Inserted Successfully</h1>");


                } else if ("update".equals(action)) {
                    // Update an existing record
                    String updateSql = "UPDATE users SET username=?, password=?, email=?, WHERE username=?";

                    PreparedStatement updateStatement = con.prepareStatement(updateSql);
                    updateStatement.setString(1, username);
                    updateStatement.setString(2, password);
                    updateStatement.setString(3, email);
                   
                    int updatedRows = updateStatement.executeUpdate();
                    updateStatement.close();
                    if (updatedRows > 0) {
                        out.println("<h1>Updated Successfully</h1>");
                    } else {
                        out.println("<h1>No records updated. Airline not found for update.</h1>");
                    }
                } else if ("delete".equals(action)) {
                    // Delete an existing record
                    String deleteSql = "DELETE FROM users WHERE username=?";
                    PreparedStatement deleteStatement = con.prepareStatement(deleteSql);
                    deleteStatement.setString(1, username);
                    int deletedRows = deleteStatement.executeUpdate();
                    deleteStatement.close();
                    if (deletedRows > 0) {
                        out.println("<h1>Deleted Successfully</h1>");
                    } else {
                        out.println("<h1>No records deleted. Airline not found for delete.</h1>");
                    }
                }
                
                st.close();
                con.close();
            } catch (ClassNotFoundException | SQLException e) {
                out.println(e);
            }
        }
    }
}
