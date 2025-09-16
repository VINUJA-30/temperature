import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class TemperatureConverterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        double temp = Double.parseDouble(request.getParameter("temp"));
        String type = request.getParameter("conversionType");
        double result;
        String output;

        if ("CtoF".equals(type)) {
            result = (temp * 9/5) + 32;
            output = temp + "°C = " + String.format("%.2f", result) + "°F";
        } else {
            result = (temp - 32) * 5/9;
            output = temp + "°F = " + String.format("%.2f", result) + "°C";
        }

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h2>Result: " + output + "</h2>");
        out.println("<a href='temperature_form.html'>Back</a>");
        out.println("</body></html>");
    }
}