package collectionfrmwrk.list;

import java.util.ArrayList;
import java.util.Iterator;

public class TestApp2 
{
	public static void main(String[] args) 
	{
		// Typesafe--->Generics
		ArrayList<String>list = new ArrayList<String>();
		
		list.add("rahul");
		list.add("ankur");
		list.add("sagar");
		list.add("ved");
		list.add("ganesh");
		
		Iterator<String> itr =	list.iterator();
		
		while (itr.hasNext()) 
		{
			String value =  itr.next();
			System.out.println(value);
		}
	}
}
