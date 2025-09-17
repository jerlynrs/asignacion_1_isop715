package org.example.asignacion_1_isop715;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "DesgloseServlet", value = "/desglose")
public class DesgloseServlet extends HttpServlet {

    private final int[] denominaciones = {2000, 1000, 500, 200, 100, 50, 25, 10, 5, 1};

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int monto = Integer.parseInt(request.getParameter("monto"));
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Resultado</title>");
        out.println("<style>");
        out.println("body {font-family: Arial; background: #f3f4f6; display:flex; justify-content:center; align-items:center; height:100vh;}");
        out.println(".resultado {background:white; padding:20px; border-radius:15px; box-shadow:0 5px 15px rgba(0,0,0,0.2); width:300px;}");
        out.println("h2 {color:#4e8cff; text-align:center;}");
        out.println("ul {list-style:none; padding:0;}");
        out.println("li {padding:5px; border-bottom:1px solid #ddd;}");
        out.println("a {display:block; margin-top:15px; text-align:center; color:white; background:#4e8cff; padding:10px; border-radius:8px; text-decoration:none;}");
        out.println("a:hover {background:#366ed8;}");
        out.println("</style></head><body>");

        out.println("<div class='resultado'>");
        out.println("<h2>Desglose</h2>");
        out.println("<ul>");

        for (int d : denominaciones) {
            int cantidad = monto / d;
            if (cantidad > 0) {
                out.println("<li>" + d + " x " + cantidad + "</li>");
                monto %= d;
            }
        }

        out.println("</ul>");
        out.println("<a href='index.jsp'>Volver</a>");
        out.println("</div>");
        out.println("</body></html>");
    }
}
