package demo;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentImplementation implements Student1{
	Connection con;
	Scanner sc=new Scanner(System.in);
	@Override
	public void addStudent() {
		System.out.println("enter the student id:");
		int id=sc.nextInt();
		System.out.println("enter the student name:");
		String name=sc.next();
		System.out.println("enter the student age:");
		int age=sc.nextInt();
		System.out.println("enter the student mark:");
		double marks=sc.nextDouble();
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/Student11", "root", "root");
			PreparedStatement ps=con.prepareStatement("insert into student11 values(?,?,?,?)");
			ps.setInt(1,id);
			ps.setString(2, name);
			ps.setInt(3, age);
			ps.setDouble(4, marks);
			
			ps.execute();
			con.close();
			System.out.println("data added");
			
		}catch (SQLException |ClassNotFoundException e) {
			e.printStackTrace();
		}
		
	}
	@Override
	public void updateStudent() {
		System.out.println("enter the name to change:");
		String name=sc.next();
		System.out.println("enter the id:");
		int id=sc.nextInt();
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/Student11", "root", "root");
			PreparedStatement ps=con.prepareStatement("update student11 set name=? where id=?");
			ps.setString(1, name);
			ps.setInt(2, id);
			ps.execute();
			con.close();
			System.out.println("data updated");
		}catch (SQLException |ClassNotFoundException e) {
			e.printStackTrace();
		}
		
		
	}
	@Override
	public void deleteStudent() {
		System.out.println("delete options");
		System.out.println("enter the id:");
		int id=sc.nextInt();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/Student11","root", "root");
			PreparedStatement ps=con.prepareStatement("delete from Student11 where id=?");
			ps.setInt(1, id);
			ps.execute();
			con.close();
			System.out.println("data deleted");
			
		}catch (SQLException |ClassNotFoundException e) {
			e.printStackTrace();
		}
		
		
	}
	@Override
	public void getAllStudent() {
		System.out.println("-----get all data------");
		System.out.println("\n1:display all \n2.display with id \n3.display with respect to high marks");
		System.out.println("enter your choice:");
		int ch=sc.nextInt();
		switch(ch) {
		case(1):{
			PreparedStatement ps;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/Student11", "root", "root");
			ps=con.prepareStatement("select * from student11");
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				System.out.println("ID:"+rs.getInt("id"));
				System.out.println("name:"+rs.getString("name"));
				System.out.println("Age:"+rs.getInt("age"));
				System.out.println("Marks:"+rs.getInt("marks"));
			}
		}catch (SQLException |ClassNotFoundException e) {
			e.printStackTrace();
		}
		
		}
		break;
		case(2):{
			PreparedStatement ps;
			System.out.println("enter your id:");
			int id=sc.nextInt();
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				con=DriverManager.getConnection("jdbc:mysql://localhost:3306/Student11", "root", "root");
				ps=con.prepareStatement("select * from student11 where id=?");
				ps.setInt(1, id);
				ps.execute();
				ResultSet rs=ps.executeQuery();
				while(rs.next()) {
					System.out.println("ID:"+rs.getInt("id"));
					System.out.println("name:"+rs.getString("name"));
					System.out.println("Age:"+rs.getInt("age"));
					System.out.println("Marks:"+rs.getInt("marks"));
				}
			}catch (SQLException |ClassNotFoundException e) {
				e.printStackTrace();
			}
			
			}
		break;
		case(3):{
			PreparedStatement ps;
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				con=DriverManager.getConnection("jdbc:mysql://localhost:3306/Student11", "root", "root");
				ps=con.prepareStatement("select * from student11 order by marks desc");
				ResultSet rs=ps.executeQuery();
				while(rs.next()) {
					System.out.println("ID:"+rs.getInt("id"));
					System.out.println("name:"+rs.getString("name"));
					System.out.println("Age:"+rs.getInt("age"));
					System.out.println("Marks:"+rs.getInt("marks"));
				}
			}catch (SQLException |ClassNotFoundException e) {
				e.printStackTrace();
			}	
		}
		break;
		default:System.out.println("invalid choice");
		}
		}
	
	@Override
	public void deleteAllStudent() {
		System.out.println("delete options");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/Student11", "root", "root");
			PreparedStatement ps=con.prepareStatement("delete from student11");
			ps.execute();
			con.close();
			System.out.println("complete data deleted");
			
		}catch (SQLException |ClassNotFoundException e) {
			e.printStackTrace();
		}
		
	}
	@Override
	public void getStudentById() {
		System.out.println("enter the id:");
		int id=sc.nextInt();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/Student11", "root", "root");
			PreparedStatement ps=con.prepareStatement("select * from student11 where id=?");
			ps.setInt(1, id);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				System.out.println("ID:"+rs.getInt(1));
				System.out.println("name:"+rs.getString(2));
				System.out.println("Age:"+rs.getInt(3));
				System.out.println("Marks:"+rs.getInt(4));
			}
			
		}catch (SQLException|ClassNotFoundException e) {
			e.printStackTrace();
		}
		
	}
	
	
	

}
