package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import DAO.AdminDAO;
import DAO.MaConnexion;

/**
 * Servlet implementation class SupprimerSalle
 */
@WebServlet("/SupprimerSalle")
public class SupprimerSalle extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idStr = request.getParameter("id");

        if (idStr != null) {
            try {
                int id = Integer.parseInt(idStr);
                AdminDAO dao = new AdminDAO(new MaConnexion());
                boolean success = dao.supprimerSalle(id);

                response.sendRedirect("./admin/gestionSalles.jsp?msg=" + (success ? "deleted" : "error"));
            } catch (Exception e) {
                e.printStackTrace();
                response.sendRedirect("./admin/gestionSalles.jsp?msg=error");
            }
        } else {
            response.sendRedirect("./admin/gestionSalles.jsp?msg=error");
        }
    }

}
