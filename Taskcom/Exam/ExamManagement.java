package Taskcom.Exam;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class ExamManagement {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Exam RollNo: ");
		int RollNo=sc.nextInt();
		sc.nextLine();
		
		System.out.print("Enter Name: ");
		String Name=sc.nextLine();
		
		System.out.print("Enter Marks: ");
		int Marks=sc.nextInt();
		
		
		String sql="INSERT INTO Exam "
				+ "(RollNo,Name,Marks)"
				+ "VALUES (?, ?, ?)";
		
		try(Connection con = DBConnection.getConnection();
				PreparedStatement ps=con.prepareStatement(sql)){
			ps.setInt(1,  RollNo);
			ps.setString(2, Name);
			ps.setInt(3, Marks);
			
			int result=ps.executeUpdate();

			if(result>0) {
				System.out.println("Exam Inserted Successfully!");
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		sc.close();
	}

}

