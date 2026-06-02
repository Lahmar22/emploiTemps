package business;

import java.sql.Date;

public class Admin extends Personne{

	public Admin() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Admin(String nom, String prenom, String email, String password, Date dateNaissance) {
		super(nom, prenom, email, password, dateNaissance);
		// TODO Auto-generated constructor stub
	}

	public Admin(String nom, String prenom, String email, String password) {
		super(nom, prenom, email, password);
		// TODO Auto-generated constructor stub
	}

	public Admin(String cne, String nom, String prenom, String email, String password, Date dateNaissance) {
		super(cne, nom, prenom, email, password, dateNaissance);
		// TODO Auto-generated constructor stub
	}

	public Admin(String nom, String prenom) {
		super(nom, prenom);
		// TODO Auto-generated constructor stub
	}
	
	
	

}
