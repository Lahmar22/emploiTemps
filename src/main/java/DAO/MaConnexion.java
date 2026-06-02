package DAO;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class MaConnexion {

	public Statement stmt;
	String url = "jdbc:mysql://localhost:3306/emploiTemps";
    String user = "root";
    String password = "";

	public MaConnexion() throws SQLException, ClassNotFoundException {
		super();
		 Class.forName("com.mysql.cj.jdbc.Driver");
         Connection con = DriverManager.getConnection(url,user,password);
		stmt = con.createStatement();
	}

	public Statement getStmt() {
		return stmt;
	}

}
