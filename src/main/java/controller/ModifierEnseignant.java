package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;

import DAO.AdminDAO;
import DAO.MaConnexion;
import business.Enseignant;

@WebServlet("/ModifierEnseignant")
public class ModifierEnseignant extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id_ens")); // the ID from the form
            String cne = request.getParameter("cne");
            String nom = request.getParameter("nom");
            String prenom = request.getParameter("prenom");
            String email = request.getParameter("email");
            Date dateNaissance = Date.valueOf(request.getParameter("date_naissance"));

            // Construct enseignant object
            Enseignant enseignant = new Enseignant();
            enseignant.setId(id);
            enseignant.setCne(cne);
            enseignant.setNom(nom);
            enseignant.setPrenom(prenom);
            enseignant.setEmail(email);
            enseignant.setDateNaissance(dateNaissance);

            // Update using DAO
            AdminDAO adminDAO = new AdminDAO(new MaConnexion());
            boolean success = adminDAO.modifierEnseignant(enseignant); // Will compare using id_ens in SQL

            // Redirect based on result
            if (success) {
                response.sendRedirect("./admin/gestionEnseignant.jsp?msg=updated");
            } else {
                response.sendRedirect("./admin/gestionEnseignant.jsp?msg=updatefail");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("./admin/gestionEnseignant.jsp?msg=error");
        }
    }
}
