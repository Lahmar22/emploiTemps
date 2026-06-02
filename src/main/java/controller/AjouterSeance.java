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
import business.Seance;

@WebServlet("/AjouterSeance")
public class AjouterSeance extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	request.setCharacterEncoding("UTF-8");
    	
    	String jour = request.getParameter("jour");
    	String heure_debut = request.getParameter("heure_debut");
    	String heure_fin = request.getParameter("heure_fin");
    	String typre = request.getParameter("type");
        int id_ens = Integer.parseInt(request.getParameter("id_enseignant"));
        int id_mdl = Integer.parseInt(request.getParameter("id_module"));
        int id_salle = Integer.parseInt(request.getParameter("id_sallee"));

        try {
            

            Seance seance = new Seance();
            seance.setJour(jour);
            seance.setHeure_debut(heure_debut);
            seance.setHeure_fin(heure_fin);;
            seance.setType(typre);
            seance.setId_ens(id_ens);
            seance.setId_mdl(id_mdl);
            seance.setId_salle(id_salle);

            AdminDAO adminDAO = new AdminDAO(new MaConnexion());
            boolean success = adminDAO.ajouterSeance(seance);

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
