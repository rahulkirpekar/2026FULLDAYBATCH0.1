package collectionfrmwrk.map;

import java.util.HashMap;
import java.util.Map;

public class TestApp1 
{
	public static void main(String[] args) 
	{
		// Notmaintain Insertion Order
		HashMap<Integer, String> map = new HashMap<>();
		
		
		map.put(11, "Rahul");// Entry[Key,value]
		map.put(1, "Kunal");
		map.put(3, "Jayant");
		map.put(78, "Ved");
		map.put(23, "Ganesh");
		map.put(60, "Ankur");

		
		for(	Map.Entry<Integer, String> e : map.entrySet()) 
		{
			System.out.println(e.getKey() +"----"+ e.getValue());
		}
	}
}
