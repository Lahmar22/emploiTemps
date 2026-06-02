package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

import DAO.AdminDAO;
import DAO.MaConnexion;
import business.Filiere;


@WebServlet("/AjouterFiliere")
public class AjouterFiliere extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	request.setCharacterEncoding("UTF-8");
    	
    	String nom = request.getParameter("nom_flr");
        String niveau = request.getParameter("niveau");

        try {
            

            Filiere filiere = new Filiere();
            filiere.setNom_flr(nom);
            filiere.setNiveau(niveau);

            AdminDAO adminDAO = new AdminDAO(new MaConnexion());
            boolean success = adminDAO.ajouterFilieres(filiere);

            if (success) {
                response.sendRedirect("./admin/gestionEmploi.jsp?msg=success");
            } else {
                response.sendRedirect("./admin/gestionEmploi.jsp?msg=error");
            }

        } catch (NumberFormatException e) {
            e.printStackTrace();
            response.sendRedirect("./admin/gestionEmploi.jsp?msg=badnumber");
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect("./admin/gestionEmploi.jsp");
    }

}
