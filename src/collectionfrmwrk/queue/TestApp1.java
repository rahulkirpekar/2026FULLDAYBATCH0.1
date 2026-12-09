package collectionfrmwrk.queue;

import java.util.PriorityQueue;

public class TestApp1 
{
	public static void main(String[] args) 
	{
		// Natural ordering
		PriorityQueue<String> queue = new PriorityQueue<>();
		
		queue.add("rahul");
		queue.add("ankur");
		queue.add("sagar");
		queue.add("jayant");
		queue.add("kishan");
		queue.add("ramesh");
		
		while(!queue.isEmpty()) 
		{
			String value = queue.poll();
			
			System.out.println(value);
		}
	}
}
