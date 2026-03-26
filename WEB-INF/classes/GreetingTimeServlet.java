
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalTime;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/GreetingTimeServlet")
public class GreetingTimeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        LocalTime now = LocalTime.now();
        String greeting;
        if (now.isBefore(LocalTime.NOON)) {
            greeting = "Good Morning!";
        } else if (now.isBefore(LocalTime.of(18, 0))) {
            greeting = "Good Afternoon!";
        } else {
            greeting = "Good Evening!";
        }
        out.println("<html><body>");
        out.println("<h1>" + greeting + "</h1>");
        out.println("</body></html>");
    }
}
