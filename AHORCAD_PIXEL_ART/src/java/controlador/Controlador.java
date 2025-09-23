package controlador;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import modelo.Palabra;
import modelo.PalabraDao;

@WebServlet("/obtenerPalabras")
public class Controlador extends HttpServlet {
    private PalabraDao palabraDAO = new PalabraDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Palabra> listaPalabras = palabraDAO.listar();

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        StringBuilder json = new StringBuilder();
        json.append("[");

        for (int i = 0; i < listaPalabras.size(); i++) {
            Palabra p = listaPalabras.get(i);
            json.append("{")
                .append("\"palabra\":\"").append(p.getPalabra()).append("\",")
                .append("\"pista1\":\"").append(p.getPista1()).append("\",")
                .append("\"pista2\":\"").append(p.getPista2()).append("\",")
                .append("\"pista3\":\"").append(p.getPista3()).append("\"")
                .append("}");

            if (i < listaPalabras.size() - 1) {
                json.append(",");
            }
        }

        json.append("]");
        response.getWriter().write(json.toString());
    }
}