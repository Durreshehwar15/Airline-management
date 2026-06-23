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

@WebServlet(urlPatterns = {"/PassengerInformation"})
public class PassengerInformation extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            String action = request.getParameter("action");
            
            try {
                Class.forName("com.mysql.jdbc.Driver");
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/airlines_db", "root", "");
                Statement st = con.createStatement();
                
               String passenger_id = request.getParameter("passenger_id");
              String first_name = request.getParameter("first_name");
String last_name = request.getParameter("last_name");
String email = request.getParameter("email");
String phone_number = request.getParameter("phone_number");

               if ("insert".equals(action)) {
                    // Insert a new record
                    String insertSql = "INSERT INTO passengers (passenger_id, first_name, last_name, email, phone_number) VALUES (?, ?, ?, ?, ?)";
                    PreparedStatement insertStatement = con.prepareStatement(insertSql);
                    insertStatement.setString(1, passenger_id);
                    insertStatement.setString(2, first_name);
                    insertStatement.setString(3, last_name);
                    insertStatement.setString(4, email);
                    insertStatement.setString(5, phone_number);
                    insertStatement.executeUpdate();
                    insertStatement.close();
                    out.println("<h1>Inserted Successfully</h1>");
                    
                
                
                } 
                
                else if ("update".equals(action)) {
                    // Update an existing record
                   String updateSql = "UPDATE passengers SET passenger_id=?, first_name=?, last_name=?, email=?, phone_number=? WHERE passenger_id=?";

PreparedStatement updateStatement = con.prepareStatement(updateSql);
updateStatement.setString(1, passenger_id);
updateStatement.setString(2, first_name);
updateStatement.setString(3, last_name);
updateStatement.setString(4, email);
updateStatement.setString(5, phone_number);
updateStatement.setString(6, passenger_id); // Added the missing parameter

                    int updatedRows = updateStatement.executeUpdate();
                    updateStatement.close();
                    if (updatedRows > 0) {
                        out.println("<h1>Updated Successfully</h1>");
                    } else {
                        out.println("<h1>No records updated. Airline not found for update.</h1>");
                    }
                } else if ("delete".equals(action)) {
                    // Delete an existing record
                  String deleteSql = "DELETE FROM passengers WHERE passenger_id=?";
PreparedStatement deleteStatement = con.prepareStatement(deleteSql);
deleteStatement.setString(1, passenger_id);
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
