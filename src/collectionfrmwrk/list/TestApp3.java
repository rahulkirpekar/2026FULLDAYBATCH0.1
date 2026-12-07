package collectionfrmwrk.list;

import java.util.ArrayList;

public class TestApp3 
{
	public static void main(String[] args) 
	{
		ArrayList<Integer> list = new ArrayList<Integer>();
		
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);
		
		ArrayList<Integer> primeList = new ArrayList<Integer>();
		
		primeList.add(11);
		primeList.add(13);
		primeList.add(17);
		primeList.add(23);
		primeList.add(29);
		
		Integer a[] = list.toArray(new Integer[0]);
		
		for (int i = 0; i < a.length; i++) 
		{
			System.out.println("a["+ i +"] : " + a[i]);
		}
		
		
//		list.removeAll(list);
//		System.out.println("list.isEmpty() : " + list.isEmpty());
		
//		list.addAll(2, primeList);
		
//		list.addAll(primeList);
		
//		list.clear();
//		System.out.println("list.isEmpty() : " + list.isEmpty());
		
//		int index = list.indexOf(700);
		
//		int index = list.lastIndexOf(70);
//		System.out.println("index : " + index);
		
		
//		for (int i = 0; i < list.size(); i++) 
//		{
//			System.out.println("list.get("+i+") : " + list.get(i));
//		}

//		System.out.println("list.contains(70) : " + list.contains(70));
		
//		list.add(3, 888);
//		list.set(4, 999);
//		list.remove(4);// 4 index value --remove
//		list.remove(Integer.valueOf(80));// values based
		
		System.out.println("------------------------------");
		
		for (int i = 0; i < list.size(); i++) 
		{
			System.out.println("list.get("+i+") : " + list.get(i));
		}
	}
}
