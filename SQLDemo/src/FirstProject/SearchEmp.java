package FirstProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class SearchEmp {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
       
		final String DB_URL="jdbc:mysql://localhost:3306/company";
		final String DB_Name="root";
		final String DB_pass="Taqui@13";
		Scanner obj=new Scanner(System.in);
		System.out.println("Enter Work Location:-");
		String workLoc=obj.next();
		System.out.println("Enter Department:-");
		String deprt=obj.next();
		System.out.println("Enter gender :-");
         String gender=obj.next();
         int flag=1;
		
		Connection con =DriverManager.getConnection(DB_URL,DB_Name,DB_pass);
		   
		StringBuilder builder=new StringBuilder("SELECT * FROM EMPLOYEE1 WHERE 1=1 ");
		 if(workLoc!=null || !workLoc.equals("null")) {
			 builder.append(" AND WORK_LOCATION = ? ");
		 }
		 if(deprt!= null || !deprt.equals("null")) {
			 builder.append(" AND EMP_DEPT = ? ");
		 }
		 if(gender!=null || !gender.equals("null")) {
			 builder.append(" AND EMP_GEMDER = ? ");
		 }
		PreparedStatement smt=  con.prepareStatement(builder.toString());
		if(workLoc!=null || !workLoc.equals("null")) {
			smt.setString(flag,workLoc);
			flag++;
		}
		if(deprt!= null || !deprt.equals("null")) {
			smt.setString(flag, deprt);
			 flag++;
		}
		if(gender!=null || !gender.equals("null")) {
			smt.setString(flag, gender);
		}
		ResultSet res= smt.executeQuery();
//		
//		while(res.next()) {
//			System.out.println(res.getInt(1) + "..." + res.getString(2));
//		}
		boolean found = false;
        while (res.next()) {
            found = true;
            System.out.println( res.getString(2));
        }

        if (!found) {
            System.out.println("No employee found matching the criteria.");
        }
		con.close();
	}
	

}
