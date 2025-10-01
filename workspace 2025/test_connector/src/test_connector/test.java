package test_connector;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class test {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		String BDD="ap2_2025";
		String url="jdbc:mysql://localhost:3306/"+BDD;
		String user="root";
		String mdp="";
		Class.forName("com.mysql.jdbc.Driver");
		Connection conn = DriverManager.getConnection(url,user,mdp);
		System.out.println("Connection OK");
		
		ResultSet resultat;
		Statement stmt = conn.createStatement();
		
		resultat=stmt.executeQuery("SELECT * from livre");
		while (resultat.next())
		{
			System.out.println(resultat.getString(1) + " - " + resultat.getString(2) + " - " + resultat.getFloat(3));
		}
		
		stmt.executeUpdate("INSERT INTO LIVRE VALUES ('11111','titre1',20,null,null)");
		
	
	}

}
