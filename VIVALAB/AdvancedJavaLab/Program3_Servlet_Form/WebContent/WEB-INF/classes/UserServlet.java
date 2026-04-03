import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/UserServlet")
public class UserServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        // Retrieve form parameters
        String name    = request.getParameter("name");
        String email   = request.getParameter("email");
        String address = request.getParameter("address");

        // Write formatted HTML response
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("  <meta charset='UTF-8'>");
        out.println("  <meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("  <title>Submitted Details</title>");
        out.println("  <style>");
        out.println("    * { margin: 0; padding: 0; box-sizing: border-box; }");
        out.println("    body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;");
        out.println("           background: #f0f4f8; display: flex; justify-content: center;");
        out.println("           align-items: center; min-height: 100vh; }");
        out.println("    .card { background: #ffffff; padding: 40px; border-radius: 12px;");
        out.println("            box-shadow: 0 4px 20px rgba(0,0,0,0.1); max-width: 480px; width: 100%; }");
        out.println("    h2 { color: #2d3748; text-align: center; margin-bottom: 28px;");
        out.println("         font-size: 22px; border-bottom: 2px solid #48bb78; padding-bottom: 12px; }");
        out.println("    .success-badge { display: block; text-align: center; background: #c6f6d5;");
        out.println("                     color: #276749; padding: 8px 16px; border-radius: 20px;");
        out.println("                     font-weight: 600; font-size: 13px; margin-bottom: 24px; }");
        out.println("    table { width: 100%; border-collapse: collapse; }");
        out.println("    th, td { padding: 14px 16px; text-align: left;");
        out.println("             border-bottom: 1px solid #e2e8f0; font-size: 15px; }");
        out.println("    th { color: #718096; font-weight: 600; width: 35%; background: #f7fafc; }");
        out.println("    td { color: #2d3748; }");
        out.println("    tr:last-child th, tr:last-child td { border-bottom: none; }");
        out.println("    .back-btn { display: block; width: 100%; margin-top: 24px; padding: 11px;");
        out.println("                background: #4a90e2; color: white; text-align: center;");
        out.println("                border-radius: 8px; text-decoration: none; font-weight: 600; font-size: 15px; }");
        out.println("    .back-btn:hover { background: #357abd; }");
        out.println("    .footer-note { text-align: center; font-size: 12px; color: #a0aec0; margin-top: 18px; }");
        out.println("  </style>");
        out.println("</head>");
        out.println("<body>");
        out.println("  <div class='card'>");
        out.println("    <h2>Submitted Details</h2>");
        out.println("    <span class='success-badge'>&#10003; Form submitted successfully!</span>");
        out.println("    <table>");
        out.println("      <tr><th>Full Name</th><td>" + name + "</td></tr>");
        out.println("      <tr><th>Email</th><td>" + email + "</td></tr>");
        out.println("      <tr><th>Address</th><td>" + address + "</td></tr>");
        out.println("    </table>");
        out.println("    <a href='index.html' class='back-btn'>&#8592; Go Back</a>");
        out.println("    <p class='footer-note'>BIKKHA &mdash; Advanced Java Lab</p>");
        out.println("  </div>");
        out.println("</body>");
        out.println("</html>");

        out.close();
    }
}
