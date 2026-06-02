<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"
    import="java.sql.*, DAO.MaConnexion, DAO.AdminDAO, java.util.List, java.util.ArrayList" %>
<%@ page import="business.Filiere" %>
<%@ page import="business.Seance" %>
<%@ page import="business.Salle" %>
<%@ page import="business.Module" %>
<%@ page import="business.Enseignant" %>
<%
    // Check if user is logged in
    String email = (String) session.getAttribute("email");
    if (email == null) {
        response.sendRedirect("../index.jsp");
        return;
    }

    String nomComplet = "";
    List<Seance> seance = new ArrayList<>();
    List<Filiere> filiere = new ArrayList<>();
    List<Salle> salle = new ArrayList<>();
    List<Module> module = new ArrayList<>();
    List<Enseignant> enseignants = new ArrayList<>();

    try {
        // Connect to database using MaConnexionDB
        

        // Use DAO to fetch nom + prenom
	    MaConnexion maConnexion = new MaConnexion();
        AdminDAO adminDAO = new AdminDAO(maConnexion);
        nomComplet = adminDAO.getNomCompletByEmail(email);
        seance = adminDAO.getSeanceNom();
        filiere = adminDAO.getFiliere();
        salle = adminDAO.getSalle();
        module = adminDAO.getModule();
        enseignants = adminDAO.getEnseignants();
        
    } catch (Exception e) {
        e.printStackTrace();
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>ZAKI-ACADEMY | Gestion Emploi tmps</title>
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
                <%= nomComplet %> 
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
        <h4 class="mb-4 text-center">Ajouter un Seance</h4>
        <%
            String msg = request.getParameter("msg");
            if ("success".equals(msg)) {
        %>
            <div class="alert alert-success text-center">✅ Seance ajouté avec succès !</div>
        <%
            } else if ("error".equals(msg)) {
        %>
            <div class="alert alert-danger text-center">❌ Échec de l'ajout de la Seance !</div>
        <%
            }
        %>

		<form method="post" action="<%= request.getContextPath() %>/AjouterSeance">
		    <div class="form-row justify-content-center">
		        <div class="form-group col-md-2">
		            <label>Jour</label>
		            <input type="text" name="jour" class="form-control" required>
		        </div>
		        <div class="form-group col-md-2">
		            <label>Heure Debut</label>
		            <input type="text" name="heure_debut" class="form-control" required>
		        </div>
		        <div class="form-group col-md-2">
		            <label>Heure fin</label>
		            <input type="text" name="heure_fin" class="form-control" required>
		        </div>
		        <div class="form-group col-md-3">
		            <label>Type</label>
		            <input type="text" name="type" class="form-control" required>
		        </div>
		
		        <div class="form-group col-md-2">
		            <label>Enseignant</label>
		            <select name="id_enseignant" class="form-control" required>
		                <option value="">-- Sélectionner --</option>
		                <%
		                    for (Enseignant e : enseignants) {
		                %>
		                    <option value="<%= e.getId() %>"><%= e.getId() %> - <%= e.getNom() %></option>
		                <%
		                    }
		                %>
		            </select>
		        </div>
		
		        <div class="form-group col-md-2">
		            <label>Module</label>
		            <select name="id_module" class="form-control" required>
		                <option value="">-- Sélectionner --</option>
		                <%
		                   
		                    for (Module m : module) {
		                %>
		                    <option value="<%= m.getId_mdl() %>"><%= m.getId_mdl() %> - <%= m.getNom_mdl() %></option>
		                <%
		                    }
		                %>
		            </select>
		        </div>
		
		        <div class="form-group col-md-3">
		            <label>Salle</label>
		            <select name="id_sallee" class="form-control" required>
		                <option value="">-- Sélectionner --</option>
		                <%
		                   
		                    for (Salle s : salle) {
		                %>
		                    <option value="<%= s.getId_salle() %>"><%= s.getId_salle() %> - <%= s.getNom_salle() %></option>
		                <%
		                    }
		                %>
		            </select>
		        </div>
		    </div>
		
		    <div class="text-center">
		        <button type="submit" class="btn btn-success mt-3">➕ Ajouter</button>
		    </div>
		</form>
    </div>
    <!-- Formulaire d'ajoute Emploi du temps -->
    <div class="card mb-5 p-4 shadow">
        <h4 class="mb-4 text-center">Ajouter un Emploi du temps</h4>
        <%
            String msg1 = request.getParameter("msg1");
            if ("success".equals(msg1)) {
        %>
            <div class="alert alert-success text-center">✅ Emploi du temps ajouté avec succès !</div>
        <%
            } else if ("error".equals(msg1)) {
        %>
            <div class="alert alert-danger text-center">❌ Échec de l'ajout de l'Emploi du temps !</div>
        <%
            }
        %>

        <form method="post" action="<%= request.getContextPath() %>/AjouterEmploi">
            <div class="form-row justify-content-center">
                
                <div class="form-group col-md-2">
                    <label>Annee universitaire</label>
                    <input type="text" name="annee_unv" class="form-control" required>
                </div>
                <div class="form-group col-md-2">
                    <label>Seance</label>
                    <select name="id_snce" class="form-control" required>
		                <option value="">-- Sélectionner --</option>
		                <%
		                    for (Seance s : seance) {
		                %>
		                    <option value="<%= s.getId_snc() %>"><%= s.getId_snc() %> - <%= s.getNom_module() %></option>
		                <%
		                    }
		                %>
		            </select>
                </div>
                <div class="form-group col-md-2">
                    <label>Filiere</label>
                     <select name="id_flre" class="form-control" required>
		                <option value="">-- Sélectionner --</option>
		                <%
		                    for (Filiere f : filiere) {
		                %>
		                    <option value="<%= f.getId_flr() %>"><%= f.getId_flr() %> - <%= f.getNiveau() %></option>
		                <%
		                    }
		                %>
		            </select>
                </div>
                
            </div>
            <div class="text-center">
                <button type="submit" class="btn btn-success mt-3">➕ Ajouter</button>
            </div>
        </form>
    </div>
    

    <!-- Liste des Seance -->
    <div class="card p-4 shadow mb-5">
        <h4 class="mb-4 text-center">Liste des Seance</h4>
         <%
		     String msg3 = request.getParameter("msg3");
			       if ("success".equals(msg3)) {
	    %>
			<div class="alert alert-success text-center">✅ Seance supprimer avec succès !</div>
		<%
			} else if ("error".equals(msg3)) {
		 %>
			<div class="alert alert-danger text-center">❌ Échec de la supprimer de le Seance !</div>
		 <%
			}
		 %>
        <div class="table-responsive">
            <table class="table table-dark table-hover text-center rounded shadow">
            
                <thead class="thead-light">
                    <tr>
                        <th>ID</th>
                        <th>Jour</th>
                        <th>Heure Debut</th>
                        <th>Heure Fin</th>
                        <th>Type</th>
                        <th>Enseignant</th>
                        <th>Module</th>
                        <th>Salle</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <% for (Seance snc : seance) { %>
                    <tr>
                        <td><%= snc.getId_snc() %></td>
                        <td><%= snc.getJour() %></td>
                        <td><%= snc.getHeure_debut() %></td>
                        <td><%= snc.getHeure_fin() %></td>
                        <td><%= snc.getType() %></td>
                        <td><%= snc.getNom_ens() %></td>
                        <td><%= snc.getNom_module() %></td>
                        <td><%= snc.getNom_salle() %></td>
                        <td>
                            <form method="post" action="<%= request.getContextPath() %>/SupprimerSeance" style="display:inline;">
                  
                                <input type="hidden" name="id" value="<%= snc.getId_snc() %>">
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
        <h4 class="mb-4 text-center">Modifier une Seance</h4>
        <%
            String msgg = request.getParameter("msgg");
            if ("updated".equals(msgg)) {
        %>
            <div class="alert alert-success text-center">✅ Seance modifié avec succès !</div>
        <%
            } else if ("updatefail".equals(msgg)) {
        %>
            <div class="alert alert-danger text-center">❌ Échec de la modification de le Seance !</div>
        <%
            }
        %>

        <form method="post" action="<%= request.getContextPath() %>/ModifierSeance">
            <div class="form-row justify-content-center">
                <div class="form-group col-md-2">
                    <label>ID</label>
                    <input type="number" name="id_snc" class="form-control" required>
                </div>
                <div class="form-group col-md-2">
                    <label>Jour</label>
                    <input type="text" name="jour" class="form-control" required>
                </div>
                <div class="form-group col-md-2">
                    <label>Heure Debut</label>
                    <input type="text" name="heure_debut" class="form-control" required>
                </div>
                <div class="form-group col-md-2">
                    <label>Heure Fin</label>
                    <input type="text" name="heure_fin" class="form-control" required>
                </div>
                <div class="form-group col-md-3">
                    <label>type</label>
                    <input type="text" name="type" class="form-control" required>
                </div>
                <div class="form-group col-md-3">
                    <label>Enseignant</label>
		            <select name="id_ens" class="form-control" required>
		                <option value="">-- Sélectionner --</option>
		                <%
		                    for (Enseignant e : enseignants) {
		                %>
		                    <option value="<%= e.getId() %>"><%= e.getId() %> - <%= e.getNom() %></option>
		                <%
		                    }
		                %>
		            </select>
		        </div>
		
		        <div class="form-group col-md-2">
		            <label>Module</label>
		            <select name="id_mdl" class="form-control" required>
		                <option value="">-- Sélectionner --</option>
		                <%
		                   
		                    for (Module m : module) {
		                %>
		                    <option value="<%= m.getId_mdl() %>"><%= m.getId_mdl() %> - <%= m.getNom_mdl() %></option>
		                <%
		                    }
		                %>
		            </select>
		        </div>
		
		        <div class="form-group col-md-3">
		            <label>Salle</label>
		            <select name="id_salle" class="form-control" required>
		                <option value="">-- Sélectionner --</option>
		                <%
		                   
		                    for (Salle s : salle) {
		                %>
		                    <option value="<%= s.getId_salle() %>"><%= s.getId_salle() %> - <%= s.getNom_salle() %></option>
		                <%
		                    }
		                %>
		            </select>
		        </div>
            </div>
            <div class="text-center">
                <button type="submit" class="btn btn-warning mt-3">✏️ Modifier</button>
            </div>
        </form>
    </div>
    <!-- Formulaire d'ajout Filier -->
    <div class="card mb-5 p-4 shadow">
        <h4 class="mb-4 text-center">Ajouter un Filiere</h4>
        <%
            String msg2 = request.getParameter("msg2");
            if ("success".equals(msg2)) {
        %>
            <div class="alert alert-success text-center">✅ Filier ajouté avec succès !</div>
        <%
            } else if ("error".equals(msg2)) {
        %>
            <div class="alert alert-danger text-center">❌ Échec de l'ajout de la Filier !</div>
        <%
            }
        %>

        <form method="post" action="<%= request.getContextPath() %>/AjouterFiliere">
            <div class="form-row justify-content-center">
                <div class="form-group col-md-2">
                    <label>Nom Filier</label>
                    <input type="text" name="nom_flr" class="form-control" required>
                </div>
                <div class="form-group col-md-2">
                    <label>Niveau</label>
                    <input type="text" name="niveau" class="form-control" required>
                </div>
                
            </div>
            <div class="text-center">
                <button type="submit" class="btn btn-success mt-3">➕ Ajouter</button>
            </div>
        </form>
    </div>

    <!-- Liste des Filier -->
    <div class="card p-4 shadow mb-5">
        <h4 class="mb-4 text-center">Liste des Filieres</h4>

        <div class="table-responsive">
            <table class="table table-dark table-hover text-center rounded shadow">
                <thead class="thead-light">
                    <tr>
                        <th>ID</th>
                        <th>Nom Filier</th>
                        <th>Niveau</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <% for (Filiere flr : filiere) { %>
                    <tr>
                        <td><%= flr.getId_flr() %></td>
                        <td><%= flr.getNom_flr() %></td>
                        <td><%= flr.getNiveau() %></td>
                        
                        <td>
                            <form method="post" action="<%= request.getContextPath() %>/SupprimerFiliere" style="display:inline;">
                                <input type="hidden" name="id" value="<%= flr.getId_flr() %>">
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
        <h4 class="mb-4 text-center">Modifier une Filiere</h4>
        <%
            String msgg2 = request.getParameter("msgg2");
            if ("success".equals(msgg2)) {
        %>
            <div class="alert alert-success text-center">✅ Filiere modifié avec succès !</div>
        <%
            } else if ("error".equals(msgg2)) {
        %>
            <div class="alert alert-danger text-center">❌ Échec de la modification de la Filiere !</div>
        <%
            }
        %>

        <form method="post" action="<%= request.getContextPath() %>/ModifierFiliere">
            <div class="form-row justify-content-center">
                <div class="form-group col-md-2">
                    <label>ID</label>
                    <input type="number" name="id_flr" class="form-control" required>
                </div>
                <div class="form-group col-md-2">
                    <label>Nom Filier</label>
                    <input type="text" name="nom_flr" class="form-control" required>
                </div>
                <div class="form-group col-md-2">
                    <label>Niveau</label>
                    <input type="text" name="niveau" class="form-control" required>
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
