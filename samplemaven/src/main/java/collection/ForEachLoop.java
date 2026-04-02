package collection;

import java.util.HashSet;
import java.util.Set;

public class ForEachLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {265,597,647,345,595};
		
		/*for(int i=1;i<arr.length;i++)
		{
			System.out.println(arr[i]);
		}*/
		
//for each loop
		// for(datatype variable name: array/collection namr
		for (int a : arr)
		{
			System.out.println(a);
		}
		
		Set <String> s= new HashSet <String> ();
		
		s.add("one");
		s.add("two");
		s.add("three");
		
		for(String b : s)
		{
			System.out.println(b);
			
		}
	}

}
