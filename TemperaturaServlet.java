/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package myapp.conversor.com;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
/**
 *
 * @author alejandrorodriguez
 */
@WebServlet(name = "TemperaturaServlet", urlPatterns = {"/TemperaturaServlet"})
public class TemperaturaServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

       
        String tempStr = request.getParameter("temperatura");
        String conversion = request.getParameter("conversion");

        double temperatura = 0;

        
        if (tempStr != null && !tempStr.trim().isEmpty()) {
            try {
                temperatura = Double.parseDouble(tempStr);
            } catch (NumberFormatException e) {
                temperatura = 0;
            }
        }

       
        if (conversion == null || conversion.trim().isEmpty()) {
            conversion = "NO_ESPECIFICADO";
        }

        
        ConversorTemperatura conversor = new ConversorTemperatura();
        double resultado = conversor.convertir(temperatura, conversion);

        
        try (PrintWriter out = response.getWriter()) {

            out.println("<html>");
            out.println("<head><title>Resultado</title></head>");
            out.println("<body>");

            out.println("<h2>Resultado de la Conversión</h2>");
            out.println("<p>Temperatura ingresada: " + temperatura + "</p>");
            out.println("<p>Tipo de conversión: " + conversion + "</p>");
            out.println("<p>Resultado: " + resultado + "</p>");

            out.println("<br><a href='index.html'>Volver</a>");

            out.println("</body>");
            out.println("</html>");
        }
    }
}