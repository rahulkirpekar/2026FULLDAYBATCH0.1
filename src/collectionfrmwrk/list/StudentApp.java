package collectionfrmwrk.list;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentApp 
{
	public static int searchStudentByRno(ArrayList<Student> list, int rno) 
	{
		for (int i = 0; i < list.size(); i++) 
		{
			Student s  = list.get(i);
			
			if(s.getRno() == rno) 
			{
				return i;
			}
		}
		return -1;
	}
	
	public static void main(String[] args) 
	{
		Scanner sc= new Scanner(System.in);
		
		int choice = 0;
		
		ArrayList<Student> list = new ArrayList<Student>();
		do 
		{
			System.out.println("Enter Student choice : ");
			System.out.println("1) For Add Student");
			System.out.println("2) For Update Student By Rno");
			System.out.println("3) For Delete Student By Rno");
			System.out.println("4) For Search Student By Rno");
			System.out.println("5) For Display All Student Recods");
			System.out.println("6) For Exit Student Application");	
			choice = sc.nextInt();
			
			Student s = null;
			
			switch(choice) 
			{
				case 1: s = new Student();
						s.scanData();
						list.add(s);
						System.out.println("Student record succssfully Inserted.");	
						break;
				case 2:
						System.out.println("Enter Student Rno which you want to Update : ");
						int rno = sc.nextInt();
						
						int index = searchStudentByRno(list, rno);
						
						if (index != -1) 
						{
							s= list.get(index);
							s.updateData();
							
							list.set(index, s);
							
							System.out.println("Student Rno : "+rno+" record updated.");
						} 
						else 
						{
							System.out.println("Student Rno : "+rno+" is not fouond in record.");
						}
						break;
				case 3:
						break;
				case 4:
						System.out.println("Enter Student Rno which you want to Search : ");
						rno = sc.nextInt();
						
						index = searchStudentByRno(list, rno);
						
						if (index != -1) 
						{
							s= list.get(index);
							s.dispData();
						} 
						else 
						{
							System.out.println("Student Rno : "+rno+" is not fouond in record.");
						}
						break;
				case 5: 
						for (int i = 0; i < list.size(); i++) 
						{
							s = list.get(i);
							s.dispData();	
						}
						break;
				case 6:
						break;
			}
			
		} while (choice!=6);
	}
}
