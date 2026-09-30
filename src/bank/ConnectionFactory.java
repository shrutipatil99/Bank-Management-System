package bank;
import java.sql.*;		//imports all JDBC classes like connection, statement, drivermanager, resultset

public class ConnectionFactory {		//help class to connect my application to database
	
	//instance variable
	public Connection con;			//con- actual database connection
	Statement stmt;					// stmt - used to run SQL query
	
	public ConnectionFactory(){			//constructor automatic run
		
		//DB opration can fail so we use try - catch
		try {
			
			//Loads oracle JDBC Driver into JVM memory 
			Class.forName("oracle.jdbc.driver.OracleDriver");		//why? drivermanger know how to connect with oracle db
			
			
			//here read/ fech the value System.getenv() & return null if din't get , hide the actual connection credentials using environment variables DB_URL instead of hardcoding 
			String dbUrl = System.getenv("DB_URL");
	        String dbUser = System.getenv("DB_USER");
	        String dbPassword = System.getenv("DB_PASSWORD");

	      //Establish the connection with database
	      
	        con = DriverManager.getConnection(dbUrl, dbUser, dbPassword);		//DriverManager- create connections and here throw error id environemt value didnt get
	        
	        //here using  statement now bcz im not passing user input here, problem- unsafe, sql injection
	        stmt = con.createStatement();					// used to execute SQL query ex SELECT * FROM login
			
			
		}
		catch (Exception e) {
			e.printStackTrace();		// if anything fails print error which is fine for development, but in a not in production environment, I understand it's better to use a logging framework
		}
	}
	
}

