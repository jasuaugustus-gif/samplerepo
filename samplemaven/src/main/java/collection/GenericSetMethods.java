package collection;


import java.util.HashSet;

import java.util.Set;

public class GenericSetMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set <String> s= new HashSet <String> ();
		
		s.add("red");
		s.add("blue");
		s.add("green");
		
		//add or merge two lists
		Set <String> s1= new HashSet <String> ();
		
		s1.add("yellow");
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
