 package controller;


import DAO.MaConnexion;
import business.Enseignant;

import java.sql.Date;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import DAO.AdminDAO;
import java.io.IOException;
import java.sql.SQLException;


@WebServlet("/AjouterEnseignant")
public class AjouterEnseignant extends HttpServlet {
	   private static final long serialVersionUID = 1L;
	   
	   protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	        request.setCharacterEncoding("UTF-8");

	        // 1. Récupérer les paramètres du formulaire
	        String cne = request.getParameter("cne");
	        String nom = request.getParameter("nom");
	        String prenom = request.getParameter("prenom");
	        String email = request.getParameter("email");
	        String password = request.getParameter("password");
	        String dateNaissanceStr = request.getParameter("date_naissance");

	        try {
	            // 2. Convertir la date
	            Date dateNaissance = Date.valueOf(dateNaissanceStr); // format : yyyy-MM-dd

	            // 3. Créer l'objet Enseignant
	            Enseignant enseignant = new Enseignant();
	            enseignant.setCne(cne);
	            enseignant.setNom(nom);
	            enseignant.setPrenom(prenom);
	            enseignant.setEmail(email);
	            enseignant.setPassword(password); // le DAO le hash
	            enseignant.setDateNaissance(dateNaissance);

	            // 4. Appeler le DAO
	            AdminDAO adminDAO = new AdminDAO(new MaConnexion());
	            boolean success = adminDAO.ajouterEnseignant(enseignant);

	            if (success) {
	                response.sendRedirect("./admin/gestionEnseignant.jsp?msg=success");
	            } else {
	                response.sendRedirect("./admin/gestionEnseignant.jsp?msg=error");
	            }

	        } catch (SQLException | ClassNotFoundException | IllegalArgumentException e) {
	            e.printStackTrace();
	            response.sendRedirect("error.jsp");
	        }
	    }

	    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	        response.sendRedirect("./admin/gestionEnseignant.jsp");
	    }


}
