package collectionfrmwrk.list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class TestApp1 
{
	public static void main(String[] args) 
	{
		ArrayList list = new ArrayList();
		
		list.add(true);//0   
		list.add(12);//1 <==itr
		list.add(34f);//2
		list.add(67L);//3
		list.add(43.6543);//4
		list.add('R');//5
		list.add("Royal");//6
		
		Student s1 = new Student(1,"Rahul",12,100);
		
		list.add(s1);//7
		
		System.out.println("list.size() : " + list.size());//8
		
//		System.out.println("list.get(0) : " + list.get(0));
		
/*		
		// 1. Simple for loop
		// Forward + Backward Direction Iterate

		for (int i = 0; i < list.size(); i++) 
		{
			Object obj = list.get(i);
			
			if (obj instanceof Student s) 
			{
//				Student s = (Student)obj;
				
				System.out.println("list.get("+ i +") : " +s.getRno()+ " " + s.getName()+" " + s.getStd()+" "  + s.getMarks());
			} 
			else 
			{
				System.out.println("list.get("+ i +") : " + obj);
			}
		}
		-------------------------------------------------------------------------
		// 2. For Each loop /  Enhanced for loop / Addvanced For loop 
		// Forward Direction Iterate

		for(Object obj : list) 
		{
			if (obj instanceof Student s) 
			{
//				Student s = (Student)obj;
				
				System.out.println(s.getRno()+ " " + s.getName()+" " + s.getStd()+" "  + s.getMarks());
			} 
			else 
			{
				System.out.println(obj);
			}
		}
		// 3. Forward Direction Iterate
		Iterator itr = list.iterator();
		
		while(itr.hasNext()) 
		{
			Object obj = itr.next();
			
			if (obj instanceof Student s) 
			{
				System.out.println(s.getRno()+ " " + s.getName()+" " + s.getStd()+" "  + s.getMarks());				
			} 
			else 
			{
				System.out.println(obj);
			}
		}
		// 4. Forward + Backward Direction Iterate
		
		ListIterator itr = 	list.listIterator();
		
		// Forward Direction Iterate
		while (itr.hasNext()) 
		{
			Object obj = (Object) itr.next();
			
			if (obj instanceof Student s) 
			{
				System.out.println(s.getRno()+ " " + s.getName()+" " + s.getStd()+" "  + s.getMarks());				
			} 
			else 
			{
				System.out.println(obj);
			}
		}
		System.out.println("----------------------------");
		// Backward Direction Iterate
		while(itr.hasPrevious()) 
		{
			Object obj = (Object) itr.previous();
			
			if (obj instanceof Student s) 
			{
				System.out.println(s.getRno()+ " " + s.getName()+" " + s.getStd()+" "  + s.getMarks());				
			} 
			else 
			{
				System.out.println(obj);
			}
		}
 */
		
		// 5. By Stream API Way
		
		list.stream().forEach(System.out::println);
		
	}
}
