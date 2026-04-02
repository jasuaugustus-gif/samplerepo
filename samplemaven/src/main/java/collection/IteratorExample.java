package collection;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class IteratorExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Set <String> s= new HashSet <String> ();
		s.add("Red");
		s.add("blue");
		s.add("green");
		s.add("yellow");
		s.add("orange");
		
		System.out.println(s);
		
		//iterator
		Iterator it= s.iterator();
		
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		
		//remove last element
		
		it.remove();
		System.out.println(s);
		
				}

}
