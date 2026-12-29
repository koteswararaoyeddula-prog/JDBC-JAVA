package Taskcom.Exam;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DisplayExam {
	public static void main(String[] args) {
		String sql="SELECT * FROM Exam";
		try (
				Connection con= DBConnection.getConnection();
				PreparedStatement ps=con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()
		){
			while (rs.next()) {
		System.out.println("ID: "+
		rs.getInt("id"));
				
		System.out.println("RollNo: "+
		rs.getInt("RollNo"));
		
				System.out.println("Name: "+
		rs.getString("Name"));
				
				System.out.println("Marks: "+
				rs.getInt("Marks"));
				
				System.out.println("--------------------------------");
	}

}catch(SQLException e) {
	e.printStackTrace();
}
}
}

