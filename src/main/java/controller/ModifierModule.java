package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


import DAO.AdminDAO;
import DAO.MaConnexion;
import business.Module;

/**
 * Servlet implementation class ModifierModule
 */
@WebServlet("/ModifierModule")
public class ModifierModule extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id_mdl")); // the ID from the form
            String nom_module = request.getParameter("nom_mdl");
            String code_module = request.getParameter("code_mdl");
            

            // Construct enseignant object
            Module module = new Module();
            module.setId_mdl(id);;
            module.setNom_mdl(nom_module);;
            module.setCode_mdl(code_module);
            

            // Update using DAO
            AdminDAO adminDAO = new AdminDAO(new MaConnexion());
            boolean success = adminDAO.modifierModule(module); // Will compare using id_ens in SQL

            // Redirect based on result
            if (success) {
                response.sendRedirect("./admin/gestionModules.jsp?msg=updated");
            } else {
                response.sendRedirect("./admin/gestionModules.jsp?msg=updatefail");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("./admin/gestionModules.jsp?msg=error");
        }
    }

}
