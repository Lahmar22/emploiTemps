package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import DAO.AdminDAO;
import DAO.MaConnexion;
import business.Filiere;


@WebServlet("/ModifierFiliere")
public class ModifierFiliere extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id_flr")); // the ID from the form
            String nom = request.getParameter("nom_flr");
            String niveau = request.getParameter("niveau");

            // Construct enseignant object
            Filiere filiere = new Filiere();
            filiere.setId_flr(id);
            filiere.setNom_flr(nom);
            filiere.setNiveau(niveau);
            

            // Update using DAO
            AdminDAO adminDAO = new AdminDAO(new MaConnexion());
            boolean success = adminDAO.modifierFiliere(filiere); // Will compare using id_ens in SQL

            // Redirect based on result
            if (success) {
                response.sendRedirect("./admin/gestionEmploi.jsp?msg=updated");
            } else {
                response.sendRedirect("./admin/gestionEmploi.jsp?msg=updatefail");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("./admin/gestionEmploi.jsp?msg=error");
        }
    }

}
