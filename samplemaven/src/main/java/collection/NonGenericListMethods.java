package collection;

import java.util.ArrayList;
import java.util.List;

public class NonGenericListMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List s= new ArrayList  (); //generic list using list interface
		// add() is used to add elements into a list
				s.add("56789");
				s.add("mango");
				s.add("orange");
				s.add("apple");
				s.add("547128");
				System.out.println(s);
				
				// get() used to get a particular element using index
				System.out.println(s.get(3));
				
				//set() used to set a new value at given index
				
				s.set(2, "strawberry");
				System.out.println(s);
				
				//index() used to find the first occurrence of an element
				System.out.println(s.indexOf("strawberry"));
				
				//used to find the last occurrence of an element
				System.out.println(s.lastIndexOf("mango"));
				System.out.println(s.lastIndexOf("apple"));
				
				//used to remove an element at specified index, we can remove elements either by index or value
				s.remove(0);
				s.remove("grape");
				System.out.println(s);
				
				//used to check weather a given element is present or not in the list result will be boolean
				System.out.println(s.contains("orange"));
				System.out.println(s.contains("mango"));
						
				//used to check weather the list id empty or not
				
				System.out.println(s.isEmpty());
				
				//used to check the size of the list
				
				System.out.println(s.size());

	}

}
