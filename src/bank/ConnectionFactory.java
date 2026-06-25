package bank;
import java.sql.*;

public class ConnectionFactory {
	//instance variable
	public Connection con;
	Statement stmt;
	
	public ConnectionFactory(){
		try {
			//Loading the Driver
			
			Class.forName("oracle.jdbc.driver.OracleDriver");
			
			String dbUrl = System.getenv("DB_URL");
	        String dbUser = System.getenv("DB_USER");
	        String dbPassword = System.getenv("DB_PASSWORD");

	      //Establish the connection with database
	      
	        con = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
	        stmt = con.createStatement();
			
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
}

