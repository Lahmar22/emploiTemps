<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"
    import="java.sql.*, DAO.MaConnexion, DAO.AdminDAO, business.Module, java.util.List, java.util.ArrayList" %>

<%
    // Check if user is logged in
    String email = (String) session.getAttribute("email");
    if (email == null) {
        response.sendRedirect("../index.jsp");
        return;
    }

    String nomComplet = "";
    List<Module> module = new ArrayList<>();

    try {
        // Connect to database using MaConnexionDB
        MaConnexion connexion = new MaConnexion();
	    AdminDAO dao = new AdminDAO(connexion);

        // Use DAO to fetch nom + prenom
	    MaConnexion maConnexion = new MaConnexion();
        AdminDAO adminDAO = new AdminDAO(maConnexion);
        nomComplet = adminDAO.getNomCompletByEmail(email);
        module = adminDAO.getModule();

        
    } catch (Exception e) {
        e.printStackTrace();
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>ZAKI-ACADEMY | Gestion Modules</title>
    <link rel="shortcut icon" href="../image/logoZaki.png">
    <link href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;500;700&display=swap" rel="stylesheet">
    <style>
        body {
            margin: 0;
            font-family: 'Poppins', sans-serif;
            background: url('../image/img.png') no-repeat center center fixed;
            background-color: #101a26;
            background-size: cover;
            color: white;
            min-height: 100vh;
            display: flex;
            flex-direction: column;
        }

        header {
            background-color: #2f3e4f;
            padding: 1rem 2rem;
            display: flex;
            align-items: center;
            justify-content: space-between;
            box-shadow: 0 2px 10px rgba(0,0,0,0.5);
            position: relative;
        }

        .header-left,
        .header-center,
        .header-right {
            display: flex;
            align-items: center;
        }

        .header-center {
            position: absolute;
            left: 50%;
            transform: translateX(-50%);
        }

        .logo img {
            height: 50px;
        }

        .navbar a {
            color: #fff;
            margin: 0 1rem;
            text-decoration: none;
            font-weight: 500;
            transition: color 0.3s ease;
        }

        .navbar a:hover, .dropdown-menu a:hover {
            color: #00bfff;
            text-decoration: underline;
        }

        .dropdown-menu {
            background-color: #052e3e;
            border: none;
            box-shadow: 0 4px 10px rgba(0,0,0,0.5);
        }

        .dropdown-menu a {
            color: white;
            padding: 0.5rem 1rem;
        }

        .dropdown-toggle::after {
            margin-left: 0.5rem;
        }

        .main-content {
            flex: 1;
            display: list-item;
            justify-content: center;
            align-items: center;
            text-align: center;
            padding: 2rem;
        }
        .card {
            background: #2f3e4f;
            border: none;
            border-radius: 20px;
            padding: 2rem;
            box-shadow: 0 4px 15px rgba(0,0,0,0.4);
            margin-bottom: 2rem;
        }

        
    </style>
</head>
<body>

<header>
    <div class="header-left logo">
        <a href="homeAdmin.jsp">
            <img src="../image/logoZaki.png" alt="Logo ENS_UMI">
        </a>
    </div>

    <div class="header-center navbar">
        <a href="homeAdmin.jsp">Home</a>
        <a href="gestionEmploi.jsp">Gestion Emploi</a>
        <a href="gestionEnseignant.jsp">Gestion Enseignants</a>
        <a href="gestionModules.jsp">Gestion Modules</a>
        <a href="gestionSalles.jsp">Gestion Salles</a>
        
    </div>

    <div class="header-right">
        <div class="dropdown">
            <a class="nav-link dropdown-toggle text-white" href="#" role="button" id="userMenuLink" data-toggle="dropdown" aria-haspopup="true" aria-expanded="false">
                <%= nomComplet %> <!-- 👈 dynamic nom prenom here -->
            </a>
            <div class="dropdown-menu dropdown-menu-right" aria-labelledby="userMenuLink">
                <a class="dropdown-item" href="profile.jsp">Profile</a>
                <a href="<%= request.getContextPath() %>/Logout" class="dropdown-item">
                   <span class="nav_name"> Déconnexion </span>  
                </a>
            </div>
        </div>
    </div>
</header>

<div class="main-content container-fluid">
    <!-- Formulaire d'ajout -->
    <div class="card mb-5 p-4 shadow">
        <h4 class="mb-4 text-center">Ajouter un Module</h4>
        <%
            String msg = request.getParameter("msg");
            if ("success".equals(msg)) {
        %>
            <div class="alert alert-success text-center">✅ Module ajouté avec succès !</div>
        <%
            } else if ("error".equals(msg)) {
        %>
            <div class="alert alert-danger text-center">❌ Échec de l'ajout de le module !</div>
        <%
            }
        %>

        <form method="post" action="<%= request.getContextPath() %>/AjouterModule">
            <div class="form-row justify-content-center">
                <div class="form-group col-md-2">
                    <label>Nom Module</label>
                    <input type="text" name="nom_mdl" class="form-control" required>
                </div>
                <div class="form-group col-md-2">
                    <label>Code Module</label>
                    <input type="text" name="code_mdl" class="form-control" required>
                </div>
                         
            </div>
            <div class="text-center">
                <button type="submit" class="btn btn-success mt-3">➕ Ajouter Module</button>
            </div>
        </form>
    </div>

    <!-- Liste des enseignants -->
    <div class="card p-4 shadow mb-5">
        <h4 class="mb-4 text-center">Liste des Modules</h4>

        <div class="table-responsive">
            <table class="table table-dark table-hover text-center rounded shadow">
                <thead class="thead-light">
                    <tr>
                        <th>ID</th>
                        <th>Nom Module</th>
                         <th>Code Module</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <% for (Module mdl : module) { %>
                    <tr>
                        <td><%= mdl.getId_mdl() %></td>
                        <td><%= mdl.getNom_mdl() %></td>
                        <td><%= mdl.getCode_mdl() %></td>
                        
                        <td>
                            <form method="post" action="<%= request.getContextPath() %>/SupprimerModule" style="display:inline;">
                                <input type="hidden" name="id" value="<%= mdl.getId_mdl() %>">
                                <button class="btn btn-sm btn-danger" onclick="return confirm('Voulez-vous vraiment supprimer cet enseignant ?');">🗑 Supprimer</button>
                            </form>
                        </td>
                    </tr>
                    <% } %>
                </tbody>
            </table>
        </div>
    </div>

    <!-- Formulaire de modification -->
    <div class="card p-4 shadow mb-5">
        <h4 class="mb-4 text-center">Modifier un module</h4>
        <%
            String msgg = request.getParameter("msgg");
            if ("success".equals(msgg)) {
        %>
            <div class="alert alert-success text-center">✅ module modifié avec succès !</div>
        <%
            } else if ("error".equals(msgg)) {
        %>
            <div class="alert alert-danger text-center">❌ Échec de la modification de le module !</div>
        <%
            }
        %>

        <form method="post" action="<%= request.getContextPath() %>/ModifierModule">
            <div class="form-row justify-content-center">
                <div class="form-group col-md-2">
                    <label>ID</label>
                    <input type="number" name="id_mdl" class="form-control" required>
                </div>
                <div class="form-group col-md-2">
                    <label>Nom Module</label>
                    <input type="text" name="nom_mdl" class="form-control" required>
                </div>
                <div class="form-group col-md-2">
                    <label>Code Module</label>
                    <input type="text" name="code_mdl" class="form-control" required>
                </div>
                
            </div>
            <div class="text-center">
                <button type="submit" class="btn btn-warning mt-3">✏️ Modifier</button>
            </div>
        </form>
    </div>
    
 
</div>

<footer class="text-center p-3">
    &copy; 2025 ZAKI-ACADEMY - Tous droits réservés.
</footer>

<!-- Bootstrap JS -->
<script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@4.5.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
