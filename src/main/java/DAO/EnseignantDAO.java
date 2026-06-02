package DAO;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import business.EmploiTemps;
import business.Enseignant;

public class EnseignantDAO {
    private Connection conn;
    MaConnexion connexion;

    public EnseignantDAO(MaConnexion maConnexion) throws SQLException {
    	this.conn = maConnexion.getStmt().getConnection();
    }

    public String getNomCompletByEmail(String email) throws SQLException {
        String nomComplet = "";
        String sql = "SELECT nom, prenom FROM enseignant WHERE email = ?";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, email);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    nomComplet = rs.getString("prenom") + " " + rs.getString("nom");
                }
            }
        }
        return nomComplet;
    }
    
    public boolean updatePassword(String email, String currentPassword, String newPassword) throws SQLException {
        String sql = "SELECT password FROM enseignant WHERE email = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, email);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            String existingHashedPassword = rs.getString("password");
            String hashedCurrentPassword = hashString(currentPassword);

            if (existingHashedPassword.equals(hashedCurrentPassword)) {
                String updateSql = "UPDATE enseignant SET password = ? WHERE email = ?";
                PreparedStatement psUpdate = conn.prepareStatement(updateSql);
                psUpdate.setString(1, hashString(newPassword));
                psUpdate.setString(2, email);
                int rowsUpdated = psUpdate.executeUpdate();
                psUpdate.close();
                rs.close();
                ps.close();
                return rowsUpdated > 0;
            }
        }

        rs.close();
        ps.close();
        return false;
    }

    
//    public List<Seance> getSeanceByEnseignant(int idEnseignant) throws SQLException {
//        List<Seance> seance = new ArrayList<>();
//        String sql = "SELECT id_snc, jour, heure_debut, heure_fin, type, id_enseignant, id_module, id_sallee " +
//                     "FROM seanceFv WHERE id_enseignant = ?";
//
//        try (PreparedStatement pst = conn.prepareStatement(sql)) {
//            pst.setInt(1, idEnseignant);
//            
//            try (ResultSet rs = pst.executeQuery()) {
//                while (rs.next()) {
//                    Seance sn = new Seance();
//                    sn.setId_snc(rs.getInt("id_snc")); 
//                    sn.setJour(rs.getString("jour"));
//                    sn.setHeure_debut(rs.getString("heure_debut"));
//                    sn.setHeure_fin(rs.getString("heure_fin"));
//                    sn.setType(rs.getString("type"));
//                    sn.setId_ens(rs.getInt("id_enseignant"));
//                    sn.setId_mdl(rs.getInt("id_module"));
//                    sn.setId_salle(rs.getInt("id_sallee"));
//
//                    seance.add(sn);
//                    idEnseignant = rs.getInt("id_enseignant");
//                }
//            }
//        }
//
//        return seance;
//    }
    
    
    
    public List<EmploiTemps> getEmploiTemps(int id_enseignant) throws SQLException {
        List<EmploiTemps> emploiTemps = new ArrayList<>();

        String sql = "SELECT e.annee_universitaire, e.id_snce, e.id_flre, " +
                     "s.jour, s.heure_debut, s.heure_fin, s.type, s.id_enseignant, " +
                     "m.nom_mdl, sa.nom_salle, f.niveau " +
                     "FROM emploiT e " +
                     "JOIN seanceFv s ON e.id_snce = s.id_snc " +
                     "JOIN enseignant ens ON s.id_enseignant = ens.id_ens " +
                     "JOIN module m ON s.id_module = m.id_mdl " +
                     "JOIN salle sa ON s.id_sallee = sa.id_salle " +
                     "JOIN filiere f ON e.id_flre = f.id_flr " +
                     "WHERE s.id_enseignant = ?";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, id_enseignant);

            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    EmploiTemps em = new EmploiTemps();
                    em.setAnnee_universitaire(rs.getString("annee_universitaire"));
                    em.setId_seance(rs.getInt("id_snce"));
                    em.setId_filiere(rs.getInt("id_flre"));
                    em.setJour(rs.getString("jour"));
                    em.setHeure_debut(rs.getString("heure_debut"));
                    em.setHeure_fin(rs.getString("heure_fin"));
                    em.setType(rs.getString("type"));
                    em.setId_ens(rs.getInt("id_enseignant"));
                    em.setNom_module(rs.getString("nom_mdl"));
                    em.setNom_salle(rs.getString("nom_salle"));
                    em.setNiveau(rs.getString("niveau"));

                    emploiTemps.add(em);
                }
            }
        }

        return emploiTemps;
    }

    public Enseignant login(String email, String password) throws Exception {
        String hashedPassword = hashString(password);
        String sql = "SELECT * FROM enseignant WHERE email = ? AND password = ?";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, email);
            pst.setString(2, hashedPassword);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    Enseignant enseignant = new Enseignant();
                    enseignant.setId(rs.getInt("id_ens"));
                    enseignant.setEmail(rs.getString("email"));
                    return enseignant;
                }
            }
        }
        return null;
    }
    
    public Enseignant uploadPassword(String email, Date dateNaissance) throws Exception {
        String sql = "SELECT * FROM enseignant WHERE email = ? AND date_naissance = ?";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, email);
            pst.setDate(2, dateNaissance);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                	Enseignant enseignant = new Enseignant();
                	enseignant.setEmail(rs.getString("email"));
                    return enseignant; 
                    
                }
            }
        }
        return null;
    }
    
    public void updatePassword(String email, String newPassword) throws Exception {
        String sql = "UPDATE enseignant SET password = ? WHERE email = ?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, hashString(newPassword));
            pst.setString(2, email);
            pst.executeUpdate();
        }
    }


    public String hashString(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] encodedHash = digest.digest(input.getBytes());
            return bytesToHex(encodedHash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    private static String bytesToHex(byte[] hash) {
        StringBuilder hexString = new StringBuilder(2 * hash.length);
        for (byte b : hash) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        return hexString.toString();
    }


}
