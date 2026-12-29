package Taskcom.Exam;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class UpdateExam {
  public static void main(String[] args) {
	  
	  String sql=
			  "UPDATE Exam SET Name = ? WHERE RollNo = ?";
	  
	  try(Connection con = DBConnection.getConnection();
			  PreparedStatement ps= con.prepareStatement(sql)) {
		  
		  ps.setString(1,  "Human Values");
		  ps.setInt(2,3202 );
		  
		  int result=ps.executeUpdate();
		  
		  if(result>0) {
			  System.out.println("Student UpdatedSuccessfully!");
		
		  }else {
			  System.out.println("Student Not Found!");
		  }
	  }catch (SQLException e) {
		  e.printStackTrace();
	  }
  }
}

