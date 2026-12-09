package collectionfrmwrk.set;

import java.util.HashSet;
import java.util.Iterator;

public class TestApp1 
{
	public static void main(String[] args) 
	{
		// Not maintain Insertion Order
		// Not allow duplicate value
		HashSet<String> set = new HashSet<String>();
		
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