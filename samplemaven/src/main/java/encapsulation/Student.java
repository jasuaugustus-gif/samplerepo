package encapsulation;

public class Student {
	private String name;
	private int age;

	public void getter()
	{
		System.out.println(name+" "+age);
	}
	public void setter(String name, int age)
	{
		this.name=name;
		this.age=age;
	}	
}