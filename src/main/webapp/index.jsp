<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>ZAKI-ACADEMY | Login</title>
    <link rel="shortcut icon" href="image/logoZaki.png">
    <link href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;500;700&display=swap" rel="stylesheet">
    <style>
        body {
            margin: 0;
            font-family: 'Poppins', sans-serif;
            background: url('image/img.png') no-repeat center center fixed;
            background-color: #101a26;
            background-size: cover;
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .login-wrapper {
            text-align: center;
            animation: fadeIn 1s ease-in-out;
        }

        .logo img {
            width: 220px;
            margin-bottom: 20px;
        }

        .login-container {
            background: #2f3e4f;
            padding: 40px 30px;
            border-radius: 20px;
            box-shadow: 0 10px 40px rgba(0, 0, 0, 0.3);
            max-width: 420px;
            margin: auto;
            animation: fadeIn 1.2s ease;
        }

        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(-20px); }
            to { opacity: 1; transform: translateY(0); }
        }

        .login-container h1 {
            font-size: 20px;
            margin-bottom: 25px;
            color: white;
        }

        .form-group label {
            font-weight: 500;
            font-size: 15px;
            color: #f1f1f1;
        }

        .form-control {
            border-radius: 8px;
            padding: 10px 12px;
            font-size: 15px;
        }

        .btn-login {
            background-color: #007bff;
            border: none;
            width: 100%;
            padding: 14px;
            font-size: 16px;
            font-weight: 500;
            color: white;
            border-radius: 8px;
            margin-top: 10px;
            transition: background-color 0.3s ease;
        }

        .btn-login:hover {
            background-color: #0056b3;
        }

        .forgot-password {
            margin-top: 15px;
            display: block;
            font-size: 14px;
            color: #00bfff;
            text-decoration: none;
            transition: color 0.3s;
        }

        .forgot-password:hover {
            color: #ffffff;
            text-decoration: underline;
        }

        /* Alert */
        .alert {
            margin-top: 15px;
            padding: 10px;
            border-radius: 8px;
            font-size: 14px;
        }
    </style>
</head>
<body>

    <div class="login-wrapper">
        <div class="logo">
            <img src="image/logoZaki.png" alt="Logo ZAKI Academy">
        </div>

        <div class="login-container">
            <h1>Gestion de l’emploi du temps des enseignants</h1>

            <%-- Affichage d'erreur si erreur dans la connexion --%>
            <%
                String error = request.getParameter("error");
                if (error != null) {
                    if ("invalid_credentials".equals(error)) {
            %>
                        <div class="alert alert-danger" role="alert">
                            Email ou mot de passe incorrect.
                        </div>
            <%
                    } else if ("server_error".equals(error)) {
            %>
                        <div class="alert alert-warning" role="alert">
                            Erreur du serveur. Veuillez réessayer plus tard.
                        </div>
            <%
                    } else if ("unknown_role".equals(error)) {
            %>
                        <div class="alert alert-info" role="alert">
                            Rôle utilisateur inconnu. Contactez l'administrateur.
                        </div>
            <%
                    }
                }
            %>

            <form action="Login" method="POST">
                <div class="form-group text-left">
                    <label for="email">Email :</label>
                    <input type="text" id="email" name="email" class="form-control" required>
                </div>
                <div class="form-group text-left">
                    <label for="password">Mot de passe :</label>
                    <input type="password" id="password" name="password" class="form-control" required>
                </div>
                <button type="submit" class="btn btn-login">Se connecter</button>
                <a href="motPasseOublie.jsp" class="forgot-password">Mot de passe oublié ?</a>
            </form>
        </div>
    </div>

</body>
</html>
