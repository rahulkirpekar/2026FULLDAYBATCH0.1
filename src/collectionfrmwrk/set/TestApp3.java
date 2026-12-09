package collectionfrmwrk.set;

import java.util.Iterator;
import java.util.TreeSet;

public class TestApp3 
{
	public static void main(String[] args) 
	{
		// Not allow duplicate values
		// Sorting - ascending order
		TreeSet<String> set = new TreeSet<>();
		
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
