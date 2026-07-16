package by.javaguru.git.mergeexperience;

import java.io.*;

import by.javaguru.git.mergeexperience.topics.Module1Topics;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/module1")
public class Module1Servlet extends HttpServlet {
    private String message;
    public void init() {
        message = "Модуль 1";
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");

        // Hello
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>" + message + "</h1>");
        out.print("<a href=\"/module4\"> ←Модуль 4</a>");
        out.print("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;");
        out.print("<a href=\"/module2\"> Модуль 2→</a>");

        out.println("<table>");
        for (Module1Topics value : Module1Topics.values())
            out.println("<tr><td>"
                    + value.getOrder() + "</td><td>"
                    + value.getTopic() + "</td><td>"
                    + value.getDesc()
                    + "</td><td><a href='/module1desc'>Подробнее</a>"
                    + "</td></tr>");

        out.println("</table>");

        out.println("</body></html>");
    }

    public void destroy() {
    }
}