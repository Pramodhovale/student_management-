package main;

import java.util.Scanner;

import dao.StudentDAoInterface;
import dao.StudentDao;
import model.Student;

public class Client {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		StudentDAoInterface dao = new StudentDao();
		System.out.println("Started the project");
		System.out.println("Welcome to Student Management Application");
		
		while(true) {
		System.out.println("\n1.Add Student" + 
				   "\n2.Show Student" +
				   "\n3.Get student based on roll number" +
				   "\n4.Delete Student" +
				   "\n5.Update Student" +
				   "\n6.Exit");
		
		System.out.println("Enter choice");
		int ch=sc.nextInt();
		
		switch(ch) {
		case 1:
			System.out.println("Add Student Details");
			System.out.println("Enter student name");
			String name = sc.next();
			System.out.println("Enter student clg name");
			String clgname = sc.next();
			System.out.println("Enter city");
			String city = sc.next();
			System.out.println("Enter Percentange");
			double percentage = sc.nextDouble();
			
			Student st = new Student(name,clgname,city,percentage);
			boolean ans=dao.insertStudent(st);
			if(ans) {
				System.out.println("Record inserted succefully!!!");
			} else {
				System.out.println("Something went wrong,Pease try again");
			}
			
			break;
			
		case 2:
			System.out.println("Show all students Details");
			dao.showAllStudent();
			break;
			
		case 3:
			System.out.println("Get student based on rollnumber");
			System.out.println("Enter the rollnumber");
			int roll = sc.nextInt();
			boolean f=dao.showStudentById(roll);
			if(!f)
				System.out.println("Student with this id not available in our system");
			else
				System.out.println("Delete Student");
			break;
			
		case 4:
			System.out.println("Delete Student");
			System.out.println("Enter the rollnum delete");
			int rollnum = sc.nextInt();
			boolean ff =dao.delete(rollnum);
			if(ff) {
				System.out.println("Record deleted successfully...");
			} else {
				System.out.println("Something went wrong");
			}
			break;
			
		case 5:
			System.out.println("Update the Student");
			System.out.println("\n1.Update name \n2.Update clgName");
			System.out.println("Enter your choice");
			int choice = sc.nextInt();
			if(choice==1) {
			 System.out.println("enter roll number");
			int rnum = sc.nextInt();
			System.out.println("Enter new name");
			String sname=sc.next();
			Student std = new Student();
			std.setName(sname);
			boolean flag=dao.update(rnum,sname,choice,std);
				if(flag) {
					System.out.println("Name is updated successfuly");
				} else {
					System.out.println("Something went wrong");
				}
			}

			break;
			
		case 6:
			System.out.println("Thank You for using student management application!!!");
			System.exit(0);
			
		default:
			System.out.println("Please enter the valid choice...");
		}
	}
	}
}
