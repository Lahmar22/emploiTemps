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
import business.EmploiTemps;


@WebServlet("/AjouterEmploi")
public class AjouterEmploi extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	request.setCharacterEncoding("UTF-8");
    	
    	String annee_universitaire = request.getParameter("annee_unv");
    	int id_seance = Integer.parseInt(request.getParameter("id_snce"));
    	int id_filiere = Integer.parseInt(request.getParameter("id_flre"));
        try {
            

           EmploiTemps emploiTemps = new EmploiTemps();
           emploiTemps.setAnnee_universitaire(annee_universitaire);
           emploiTemps.setId_seance(id_seance);
           emploiTemps.setId_filiere(id_filiere);

            AdminDAO adminDAO = new AdminDAO(new MaConnexion());
            boolean success = adminDAO.ajouterEmploi(emploiTemps);

            if (success) {
                response.sendRedirect("./admin/gestionEmploi.jsp?msg1=success");
            } else {
                response.sendRedirect("./admin/gestionEmploi.jsp?msg1=error");
            }

        } catch (NumberFormatException e) {
            e.printStackTrace();
            response.sendRedirect("./admin/gestionEmploi.jsp?msg1=badnumber");
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect("./admin/gestionEmploi.jsp");
    }

}
