import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class SetCookies extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.setContentType("text/html");
        String username = req.getParameter("username");
        if (username != null) {
            res.addCookie(new Cookie("username", username));
        }
        PrintWriter out = res.getWriter();
        out.println("<html><body>");
        out.println("<h2>Cookies Saved.</h2>");
        out.println("<p>Bikram Khadka</p></body></html>");
    }
}