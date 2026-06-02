package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import DAO.MaConnexion;
import DAO.EnseignantDAO;
import DAO.AdminDAO;

import java.io.IOException;
import java.sql.Connection;

@WebServlet("/ModifierPW")
public class ModifierPW extends HttpServlet {
    private static final long serialVersionUID = 1L;
       
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        String email = (String) session.getAttribute("email");
        String role = (String) session.getAttribute("role");

        if (email == null || role == null) {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
            return;
        }

        String currentPassword = request.getParameter("currentPassword");
        String newPassword = request.getParameter("newPassword");
        String confirmPassword = request.getParameter("confirmPassword");

        String profilePage = role.equals("admin") ? "/admin/profile.jsp" : "/enseignants/profile.jsp";

        if (newPassword == null || confirmPassword == null || !newPassword.equals(confirmPassword)) {
            session.setAttribute("error", "Le nouveau mot de passe et la confirmation ne correspondent pas.");
            response.sendRedirect(request.getContextPath() + profilePage);
            return;
        }

        try {
            MaConnexion maConnexion = new MaConnexion();
            Connection connection = maConnexion.getStmt().getConnection();

            boolean updated = false;

            if ("enseignant".equals(role)) {
                EnseignantDAO enseignantDAO = new EnseignantDAO(maConnexion);
                updated = enseignantDAO.updatePassword(email, currentPassword, newPassword);
            } else if ("admin".equals(role)) {
                AdminDAO adminDAO = new AdminDAO(maConnexion);
                updated = adminDAO.updatePassword(email, currentPassword, newPassword);
            }

            if (updated) {
                response.sendRedirect(request.getContextPath() + profilePage + "?msg2=success");
            } else {
                response.sendRedirect(request.getContextPath() + profilePage + "?msg2=error");
            }

            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("error", "Erreur lors de la mise à jour du mot de passe.");
            response.sendRedirect(request.getContextPath() + profilePage + "?msg2=error");
        }
    }
}
