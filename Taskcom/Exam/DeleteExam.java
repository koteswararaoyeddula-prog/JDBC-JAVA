package Taskcom.Exam;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class DeleteExam {
	public static void main(String[] args) {
		String sql="DELETE FROM Exam WHERE Marks = ?";
		
		try(
			
				Connection con=DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
			
			ps.setInt(1, 90);
			
			int result=ps.executeUpdate();
			
			if(result>0) {
				System.out.println("Student Deleted Successfully!");
			}else {
				System.out.println("Student Not Found!");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

}

