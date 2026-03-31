import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class ColorServlet extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.setContentType("text/html");
        String c = req.getParameter("color");
        if (c == null)
            c = "white";
        PrintWriter out = res.getWriter();
        out.println("<html><body bgcolor='" + c + "'>");
        out.println("<h2>Color set to: " + c + "</h2>");
        out.println("<p>Bikram Khadka</p></body></html>");
    }
}