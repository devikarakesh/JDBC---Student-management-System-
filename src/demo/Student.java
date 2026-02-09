package demo;

import java.util.Scanner;

public class Student{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the username:");
		String uname=sc.next();
		System.out.println("enter the email id:");
		String email=sc.next();
		
		if(email.contains("@")&& email.contains(".")) {
			System.out.println("enter the password:");
			String pw=sc.next();
			if(pw.length()>6) {
				System.out.println("welcome");
			}else {
				System.out.println("your password does not contain 6 letters");
			}
		}
		Student1 si=new StudentImplementation();
		while(true) {
			System.out.println("1:addStudent \n2:UpdateStudent");
			System.out.println("3:deleteStudent \n4:.GetAllStudent");
			System.out.println("5:DeleteAllStudent \n6:GetStudentById \n7:Exit");
			int ch=sc.nextInt();
			switch(ch) {
			case 1:si.addStudent();
			       break;
			case 2:si.updateStudent();
			       break;
			case 3:si.deleteStudent();
			       break;
			case 4:si.getAllStudent();
			       break;
			case 5:si.deleteAllStudent();
			       break;
			case 6:si.getStudentById();
			       break;
			case 7: System.out.println("thank you");
			        System.exit(0);
			        break;
			default:System.out.println("invalid choice");        
			}
		}
	
	}

}
