package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

import DAO.AdminDAO;
import DAO.EnseignantDAO;
import DAO.MaConnexion;

@WebServlet("/ModifierPassword")
public class ModifierPassword extends HttpServlet {
    private static final long serialVersionUID = 1L;
       
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        String email = (String) session.getAttribute("email");
        String role = (String) session.getAttribute("role"); // NEW: get role

        if (email == null || role == null) {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
            return;
        }

        String newPassword = request.getParameter("newPassword");
        String confirmPassword = request.getParameter("confirmPassword");

        if (newPassword == null || confirmPassword == null || !newPassword.equals(confirmPassword)) {
            session.setAttribute("error", "Le nouveau mot de passe et la confirmation ne correspondent pas.");
            response.sendRedirect(request.getContextPath() + "/motPasseOublie.jsp");
            return;
        }

        MaConnexion maConnexion = null;
        Connection connection = null;

        try {
            maConnexion = new MaConnexion();
            connection = maConnexion.getStmt().getConnection();

            if ("admin".equals(role)) {
                AdminDAO adminDAO = new AdminDAO(maConnexion);
                adminDAO.updatePassword(email, newPassword);
            } else if ("enseignant".equals(role)) {
                EnseignantDAO enseignantDAO = new EnseignantDAO(maConnexion);
                enseignantDAO.updatePassword(email, newPassword); // Assurez-vous que cette méthode existe
            } else {
                session.setAttribute("error", "Rôle utilisateur non reconnu.");
                response.sendRedirect(request.getContextPath() + "/motPasseOublie.jsp?msg2=error");
                return;
            }

            response.sendRedirect(request.getContextPath() + "/index.jsp");

        } catch (SQLException e) {
            e.printStackTrace();
            session.setAttribute("error", "Erreur SQL lors de la mise à jour du mot de passe.");
            response.sendRedirect(request.getContextPath() + "/motPasseOublie.jsp?msg2=error");
        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("error", "Erreur lors de la mise à jour du mot de passe.");
            response.sendRedirect(request.getContextPath() + "/motPasseOublie.jsp?msg2=error");
        } finally {
            try {
                if (connection != null && !connection.isClosed()) {
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
