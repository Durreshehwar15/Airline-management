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

@WebServlet(urlPatterns = {"/flightbooking"})
public class flightbooking extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            String action = request.getParameter("action");
            
            try {
                Class.forName("com.mysql.jdbc.Driver");
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/airlines_db", "root", "");
                Statement st = con.createStatement();
                
               String flight_id = request.getParameter("flight_id");
               String airline_id = request.getParameter("airline_id");
               String flight_number = request.getParameter("flight_number");
               String departure_city = request.getParameter("departure_city");
               String arrival_city = request.getParameter("arrival_city");
               String departure_time = request.getParameter("departure_time");
               String arrival_time = request.getParameter("arrival_time");
               String price = request.getParameter("price");
               String passenger_id = request.getParameter("passenger_id");
              String seat_class = request.getParameter("seat_class");

                if ("insert".equals(action)) {
                    // Insert a new record
               String insertSql = "INSERT INTO flights (flight_id, airline_id, flight_number, departure_city, arrival_city, departure_time, arrival_time, price, passenger_id, seat_class) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement insertStatement = con.prepareStatement(insertSql);
                 insertStatement.setString(1, flight_id);
                  insertStatement.setString(2, airline_id);
                   insertStatement.setString(3, flight_number);
                    insertStatement.setString(4, departure_city);
                    insertStatement.setString(5, arrival_city);
                    insertStatement.setString(6, departure_time);
                   insertStatement.setString(7, arrival_time);
                     insertStatement.setString(8, price);
                    insertStatement.setString(9, passenger_id);
                    insertStatement.setString(10, seat_class);
                    insertStatement.executeUpdate();
                    insertStatement.close();
                    out.println("<h1>Inserted Successfully</h1>");
                } else if ("update".equals(action)) {
                    // Update an existing record
                    String updateSql = "UPDATE flights SET airline_id=?, flight_number=?, departure_city=?, arrival_city=?, departure_time=?, arrival_time=?, price=?, passenger_id=?, seat_class=? WHERE flight_id=?";
PreparedStatement updateStatement = con.prepareStatement(updateSql);
updateStatement.setString(1, airline_id);
updateStatement.setString(2, flight_number);
updateStatement.setString(3, departure_city);
updateStatement.setString(4, arrival_city);
updateStatement.setString(5, departure_time);
updateStatement.setString(6, arrival_time);
updateStatement.setString(7, price);
updateStatement.setString(8, passenger_id);
updateStatement.setString(9, seat_class);
updateStatement.setString(10, flight_id);
                    int updatedRows = updateStatement.executeUpdate();
                    updateStatement.close();
                    if (updatedRows > 0) {
                        out.println("<h1>Updated Successfully</h1>");
                    } else {
                        out.println("<h1>No records updated. Airline not found for update.</h1>");
                    }
                } else if ("delete".equals(action)) {
                    // Delete an existing record
                   String deleteSql = "DELETE FROM flights WHERE flight_id=?";
PreparedStatement deleteStatement = con.prepareStatement(deleteSql);
deleteStatement.setString(1, flight_id);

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
