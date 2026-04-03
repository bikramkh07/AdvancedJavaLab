import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class ReadCookies extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<html><body><h2>Cookies:</h2>");
        Cookie[] cookies = req.getCookies();
        if (cookies != null) {
            for (Cookie c : cookies)
                out.println("<p>" + c.getName() + ": " + c.getValue() + "</p>");
        } else {
            out.println("<p>No cookies found.</p>");
        }
        out.println("<p>Bikram Khadka</p></body></html>");
    }
}