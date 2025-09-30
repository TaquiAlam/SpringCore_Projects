package FirstProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;



public class jdbc {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		//Class.forName("com.mysql.cj.jdbc.Driver");
	  final String DB_URL="jdbc:mysql://localhost:3306/Book_DB";
		
        Connection con=DriverManager.getConnection(DB_URL,"root","Taqui@13");
        // Execute statements (DML)
        String st="INSERT INTO Books VALUES('java',101,2000),('maths',102,3000),('JDBC',103,2000)";
        Statement smt=con.createStatement();
       int row= smt.executeUpdate(st);
        System.out.println("Rows Effected:-" + row);
        con.close();
        
        
	}

}
  