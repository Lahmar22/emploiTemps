package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;

import DAO.AdminDAO;
import DAO.MaConnexion;
import business.Admin;

@WebServlet("/AjouterAdmin")
public class AjouterAdmin extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        // 1. Récupérer les paramètres du formulaire
        String nom = request.getParameter("nom_admin");
        String prenom = request.getParameter("prenom_admin");
        String email = request.getParameter("email_admin");
        String dateNaissanceStr = request.getParameter("date_admin");
        String password = request.getParameter("password_admin");
       

        try {
        	Date dateNaissance = Date.valueOf(dateNaissanceStr);
            
            // 3. Créer l'objet Admin
            Admin admin = new Admin();
            admin.setNom(nom);
            admin.setPrenom(prenom);
            admin.setEmail(email);
            admin.setDateNaissance(dateNaissance);
            admin.setPassword(password); // le DAO le hash

            // 4. Appeler le DAO
            AdminDAO adminDAO = new AdminDAO(new MaConnexion());
            boolean success = adminDAO.ajouterAdmin(admin);

            if (success) {
                response.sendRedirect("./admin/profile.jsp?msg=success");
            } else {
                response.sendRedirect("./admin/profile.jsp?msg=error");
            }

        } catch (SQLException | ClassNotFoundException | IllegalArgumentException e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect("./admin/profile.jsp");
    }

}
