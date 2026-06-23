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

@WebServlet("/ViewAirlinesServlet")
public class ViewAirlinesServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/airlines_db", "root", "");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM airlines");
            
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Airlines List</title>");
            out.println("</head>");
            out.println("<body>");
            
            out.println("<h1>Airlines List</h1>");
            out.println("<table border='1'>");
            out.println("<tr>");
            out.println("<th>Airline ID</th>");
            out.println("<th>Name</th>");
            out.println("<th>Country</th>");
            out.println("<th>Rating</th>");
            out.println("<th>Website</th>");
            out.println("</tr>");
            
            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getString("airline_id") + "</td>");
                out.println("<td>" + rs.getString("name") + "</td>");
                out.println("<td>" + rs.getString("country") + "</td>");
                out.println("<td>" + rs.getString("rating") + "</td>");
                out.println("<td>" + rs.getString("website") + "</td>");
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
