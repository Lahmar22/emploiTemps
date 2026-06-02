package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import DAO.AdminDAO;
import DAO.MaConnexion;


@WebServlet("/SupprimerModule")
public class SupprimerModule extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idStr = request.getParameter("id");

        if (idStr != null) {
            try {
                int id = Integer.parseInt(idStr);
                AdminDAO dao = new AdminDAO(new MaConnexion());
                boolean success = dao.supprimerModule(id);

                response.sendRedirect("./admin/gestionModules.jsp?msg=" + (success ? "deleted" : "error"));
            } catch (Exception e) {
                e.printStackTrace();
                response.sendRedirect("./admin/gestionModules.jsp?msg=error");
            }
        } else {
            response.sendRedirect("./admin/gestionModules.jsp?msg=error");
        }
    }

}
