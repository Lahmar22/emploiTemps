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
import business.Module;

@WebServlet("/AjouterModule")
public class AjouterModule extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        // 1. Récupérer les paramètres du formulaire
        String nom_module = request.getParameter("nom_mdl");
        String code_module = request.getParameter("code_mdl");
        

        try {
            

            // 3. Créer l'objet Module
            Module module = new Module();
            module.setNom_mdl(nom_module);
            module.setCode_mdl(code_module);;
            

            // 4. Appeler le DAO
            AdminDAO adminDAO = new AdminDAO(new MaConnexion());
            boolean success = adminDAO.ajouterModule(module);

            if (success) {
                response.sendRedirect("./admin/gestionModules.jsp?msg=success");
            } else {
                response.sendRedirect("./admin/gestionModules.jsp?msg=error");
            }

        } catch (SQLException | ClassNotFoundException | IllegalArgumentException e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect("./admin/gestionModules.jsp");
    }

}
