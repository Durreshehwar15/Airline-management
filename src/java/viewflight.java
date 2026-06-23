import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/viewflight")
public class viewflight extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/airlines_db", "root", "");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM flights");
            
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Flights List</title>");
            out.println("</head>");
            out.println("<body>");
            
            out.println("<h1>Flights List</h1>");
            out.println("<table border='1'>");
            out.println("<tr>");
            out.println("<th>Flight ID</th>");
            out.println("<th>Airline ID</th>");
            out.println("<th>Flight Number</th>");
            out.println("<th>Departure City</th>");
            out.println("<th>Arrival City</th>");
            out.println("<th>Departure Time</th>");
            out.println("<th>Arrival Time</th>");
            out.println("<th>Price</th>");
            out.println("<th>Passenger ID</th>");
            out.println("<th>Seat Class</th>");
            out.println("</tr>");
            
            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getString("flight_id") + "</td>");
                out.println("<td>" + rs.getString("airline_id") + "</td>");
                out.println("<td>" + rs.getString("flight_number") + "</td>");
                out.println("<td>" + rs.getString("departure_city") + "</td>");
                out.println("<td>" + rs.getString("arrival_city") + "</td>");
                out.println("<td>" + rs.getString("departure_time") + "</td>");
                out.println("<td>" + rs.getString("arrival_time") + "</td>");
                out.println("<td>" + rs.getString("price") + "</td>");
                out.println("<td>" + rs.getString("passenger_id") + "</td>");
                out.println("<td>" + rs.getString("seat_class") + "</td>");
                out.println("</tr>");
            }
            
            out.println("</table>");
            out.println("</body>");
            out.println("</html>");
            
            rs.close();
            st.close();
            con.close();
        } catch (Exception e) {
            out.println(e);
        }
    }
}

