package controller;

import java.io.IOException;
import java.sql.SQLException;

import DAO.AdminDAO;
import DAO.MaConnexion;
import business.Salle;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AjouterSalle")
public class AjouterSalle extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	request.setCharacterEncoding("UTF-8");
    	
    	String nom = request.getParameter("nom_salle");
        int capacite = Integer.parseInt(request.getParameter("capacite"));

        try {
            

            Salle salle = new Salle();
            salle.setNom_salle(nom);
            salle.setCapacite(capacite); 

            AdminDAO adminDAO = new AdminDAO(new MaConnexion());
            boolean success = adminDAO.ajouterSalle(salle);

            if (success) {
                response.sendRedirect("./admin/gestionSalles.jsp?msg=success");
            } else {
                response.sendRedirect("./admin/gestionSalles.jsp?msg=error");
            }

        } catch (NumberFormatException e) {
            e.printStackTrace();
            response.sendRedirect("./admin/gestionSalles.jsp?msg=badnumber");
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect("./admin/gestionSalles.jsp");
    }
}
