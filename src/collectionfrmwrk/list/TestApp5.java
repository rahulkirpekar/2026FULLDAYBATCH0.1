package collectionfrmwrk.list;

import java.util.Iterator;
import java.util.Vector;

public class TestApp5 
{
	public static void main(String[] args) 
	{
		Vector<String> list = new Vector<String>();
		
		list.add("rahul");
		list.add("ankur");
		list.add("ganesh");
		list.add("ved");
		list.add("kunal");
		list.add("sagar");
		
		Iterator<String> itr = list.iterator();
		
		while (itr.hasNext()) 
		{
			String name = (String) itr.next();
			System.out.println(name);
		}
	}
}
