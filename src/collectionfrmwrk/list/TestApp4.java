package collectionfrmwrk.list;

import java.util.Iterator;
import java.util.LinkedList;

public class TestApp4 
{
	public static void main(String[] args) 
	{
		LinkedList<String> list = new LinkedList<String>();
		
		list.add("rahul");
		list.add("ankur");
		list.add("sagar");
		list.add("sujal");
		list.add("arjun");
		list.add("ved");
		
		
		Iterator<String> itr =	list.iterator();
		
		while (itr.hasNext()) 
		{
			String value= (String) itr.next();
			System.out.println(value);
		}
		
	}
}
