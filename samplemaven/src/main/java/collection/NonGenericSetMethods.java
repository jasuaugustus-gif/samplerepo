package collection;

import java.util.HashSet;
import java.util.Set;

public class NonGenericSetMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set s = new HashSet();
		
		s.add("red");
		s.add(265);
		s.add("green");
		
		//add or merge two lists
		Set s1= new HashSet ();
		
		s1.add("987");
		s1.add("white");
		
		s.addAll(s1);//add all elements of s1 to s
		System.out.println(s);
		
		//contains()
		
		System.out.println(s.contains("white"));
		
		//check whether 1 set of all elements contains in another set
		
		System.out.println(s.containsAll(s1));
		System.out.println(s1.containsAll(s));
		
		
		System.out.println(s.isEmpty());
		
		//remove()
		s.remove("yellow");
		System.out.println(s);
		
		//used to remove all the elements from 1 set
		
		s.removeAll(s1);
		System.out.println(s);
		
		//
		
		System.out.println(s.size());
		System.out.println(s1.size());
		
		//to delete all the elements, but the structure remains
		s.clear();
		System.out.println(s);
	}

}
