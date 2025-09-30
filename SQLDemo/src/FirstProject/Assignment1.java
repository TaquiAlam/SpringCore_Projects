package FirstProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
import java.sql.SQLException;

public class Assignment1 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		String URL_DB="jdbc:mysql://localhost:3306/Book_DB";
		 final String DB_Name="root";
		 final String DB_PASSWORD="Taqui@13";
		 Scanner obj=new Scanner(System.in);
		 System.out.println("Enter price :-");
		 int Given_price=obj.nextInt();
//		 final String SQLS="SELECT * FROM Books WHERE ";
		 StringBuilder SQLS=new StringBuilder("SELECT * FROM Books");
		 
		 Connection con= DriverManager.getConnection(URL_DB,DB_Name,DB_PASSWORD);
		 if(Given_price>0) {
			 SQLS.append(" WHERE price <= ?");
		 }
		 
		 PreparedStatement pswt=con.prepareStatement(SQLS.toString());
		 if(Given_price>0) {
			 pswt.setInt(1, Given_price);
		 }
		 
		 ResultSet res=pswt.executeQuery();
		 while(res.next()) {
			 System.out.println(res.getString(1));
		 }
		 
		 con.close();
	}

}
