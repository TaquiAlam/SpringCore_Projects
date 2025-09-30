package FirstProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

public class book_DB_print {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		
		String URL_DB="jdbc:mysql://localhost:3306/Book_DB";
		 final String DB_Name="root";
		 final String DB_PASSWORD="Taqui@13";
		 final String SQLS="SELECT * FROM Books";
      Connection con= DriverManager.getConnection(URL_DB,DB_Name,DB_PASSWORD);
      //Statement likhna hain
          Statement smt= con.createStatement();
       ResultSet res=   smt.executeQuery(SQLS);
       while(res.next()) {
    	   System.out.println(res.getString(1) + "..." + res.getInt(2) + "..." + res.getInt(3));
       }
          
      con.close();
	}

}
