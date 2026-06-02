package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import DAO.AdminDAO;
import DAO.MaConnexion;
import business.Seance;


@WebServlet("/ModifierSeance")
public class ModifierSeance extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id_snc")); // the ID from the form
            String jour = request.getParameter("jour");
        	String heure_debut = request.getParameter("heure_debut");
        	String heure_fin = request.getParameter("heure_fin");
        	String typre = request.getParameter("type");
            int id_ens = Integer.parseInt(request.getParameter("id_ens"));
            int id_mdl = Integer.parseInt(request.getParameter("id_mdl"));
            int id_salle = Integer.parseInt(request.getParameter("id_salle"));

            // Construct seance object
            Seance seance = new Seance();
            seance.setId_snc(id);
            seance.setJour(jour);
            seance.setHeure_debut(heure_debut);
            seance.setHeure_fin(heure_fin);;
            seance.setType(typre);
            seance.setId_ens(id_ens);
            seance.setId_mdl(id_mdl);
            seance.setId_salle(id_salle);

            // Update using DAO
            AdminDAO adminDAO = new AdminDAO(new MaConnexion());
            boolean success = adminDAO.modifierSeance(seance); 

            // Redirect based on result
            if (success) {
                response.sendRedirect("./admin/gestionEmploi.jsp?msgg=updated");
            } else {
                response.sendRedirect("./admin/gestionEmploi.jsp?msgg=updatefail");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("./admin/gestionEmploi.jsp?msgg=error");
        }
    }

}
