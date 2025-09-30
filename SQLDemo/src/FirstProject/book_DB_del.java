package FirstProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;
public class book_DB_del {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		  final String DB_URL="jdbc:mysql://localhost:3306/Book_DB";
			
	        Connection con=DriverManager.getConnection(DB_URL,"root","Taqui@13");
	        // Execute statements (DML)
	        String st="DELETE FROM BOOkS ";
	        Statement smt=con.createStatement();
	       int row= smt.executeUpdate(st);
	        System.out.println("Rows Effected:-" + row);
	        con.close();
	}

}
