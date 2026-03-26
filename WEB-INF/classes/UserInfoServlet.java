
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
@WebServlet("/UserInfoServlet")
public class UserInfoServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username
                = request.getParameter("username");
        String address
                = request.getParameter("address");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>User Information</h2>");
        out.println("<p>Username: " + username + "</p>");
        out.println("<p>Address: " + address + "</p>");
        out.println("</body></html>");
    }
}
