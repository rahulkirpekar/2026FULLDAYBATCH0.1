package collectionfrmwrk.set;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class TestApp2 
{
	public static void main(String[] args) 
	{
		// Not allow duplicate values
		// Maintain Insertion order
		LinkedHashSet<String> set = new LinkedHashSet<String>();
		
		set.add("rahul");
		set.add("ankur");
		set.add("rakesh");
		set.add("kunal");
		set.add("ankur");
		set.add("rakesh");
		set.add("kunal");
		set.add("shivu");
		set.add("jayant");
		set.add("ankur");
		set.add("rakesh");
		set.add("kunal");
		
		
		Iterator<String> itr = 	set.iterator();
		
		while (itr.hasNext()) 
		{
			String value = (String) itr.next();
			
			System.out.println("value : " + value);
		}
	}
}
