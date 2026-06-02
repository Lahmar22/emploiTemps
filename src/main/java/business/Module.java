package business;

public class Module {
	private int id_mdl;
	private String nom_mdl;
	private String code_mdl;
	
	public Module() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Module(int id_mdl, String nom_mdl, String code_mdl) {
		super();
		this.id_mdl = id_mdl;
		this.nom_mdl = nom_mdl;
		this.code_mdl = code_mdl;
	}
	public Module(String nom_mdl, String code_mdl) {
		super();
		this.nom_mdl = nom_mdl;
		this.code_mdl = code_mdl;
	}

	public int getId_mdl() {
		return id_mdl;
	}

	public void setId_mdl(int id_mdl) {
		this.id_mdl = id_mdl;
	}

	public String getNom_mdl() {
		return nom_mdl;
	}

	public void setNom_mdl(String nom_mdl) {
		this.nom_mdl = nom_mdl;
	}

	public String getCode_mdl() {
		return code_mdl;
	}

	public void setCode_mdl(String code_mdl) {
		this.code_mdl = code_mdl;
	}
	
	
	
	

}
