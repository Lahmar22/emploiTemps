package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import DAO.AdminDAO;
import DAO.MaConnexion;
import business.Salle;

/**
 * Servlet implementation class ModifierSalle
 */
@WebServlet("/ModifierSalle")
public class ModifierSalle extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id_salle")); // the ID from the form
            String nom = request.getParameter("nom_salle");
            int capacite = Integer.parseInt(request.getParameter("capacite"));

            // Construct enseignant object
            Salle salle = new Salle();
            salle.setId_salle(id);
            salle.setNom_salle(nom);
            salle.setCapacite(capacite);
            

            // Update using DAO
            AdminDAO adminDAO = new AdminDAO(new MaConnexion());
            boolean success = adminDAO.modifierSalle(salle); // Will compare using id_ens in SQL

            // Redirect based on result
            if (success) {
                response.sendRedirect("./admin/gestionSalles.jsp?msg=updated");
            } else {
                response.sendRedirect("./admin/gestionSalles.jsp?msg=updatefail");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("./admin/gestionSalles.jsp?msg=error");
        }
    }
}
