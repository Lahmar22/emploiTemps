package business;

import java.sql.Date;

public class Enseignant extends Personne{
	private int id ;

	public Enseignant() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Enseignant(int id , String cne, String nom, String prenom, String email, String password, Date dateNaissance) {
		super(cne, nom, prenom, email, password, dateNaissance);
		this.id = id; 
		// TODO Auto-generated constructor stub
	}
	public Enseignant(String cne, String nom, String prenom, String email, String password, Date dateNaissance) {
		super(cne, nom, prenom, email, dateNaissance);
		
	}
	
	public Enseignant(int id , String cne,String nom, String prenom, String email,  Date dateNaissance) {
		super(cne, nom, prenom, email, dateNaissance);
		this.id = id; 
		// TODO Auto-generated constructor stub
	}
	
	

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	

	
	

}
