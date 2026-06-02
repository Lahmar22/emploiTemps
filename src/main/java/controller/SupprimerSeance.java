package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import DAO.AdminDAO;
import DAO.MaConnexion;


@WebServlet("/SupprimerSeance")
public class SupprimerSeance extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idStr = request.getParameter("id");

        if (idStr != null) {
            try {
                int id = Integer.parseInt(idStr);
                AdminDAO dao = new AdminDAO(new MaConnexion());
                boolean success = dao.supprimerSeance(id);

                if (success) {
                    response.sendRedirect("./admin/gestionEmploi.jsp?msg3=success");
                } else {
                    response.sendRedirect("./admin/gestionEmploi.jsp?msg3=error");
                }
            } catch (Exception e) {
                e.printStackTrace();
                response.sendRedirect("./admin/gestionEmploi.jsp?msg3=error");
            }
        } else {
            response.sendRedirect("./admin/gestionEmploi.jsp?msg3=error");
        }
    }

}
