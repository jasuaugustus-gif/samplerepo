package InterfaceExample;

public class ChildInterface implements ParenInterface {
	public void sum() {
		System.out.println("sum");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChildInterface obj=new ChildInterface();
		obj.display();
		obj.print();
		obj.sum();
		
		//Reference creation
		
		ParenInterface ref = new ChildInterface();
		ref.display();
		ref.print();
		//ref.sum(); not possible
		
	}

	@Override
	public void display() {
		// TODO Auto-generated method stub
		System.out.println("Display Interface");
	}

	@Override
	public void print() {
		// TODO Auto-generated method stub
		System.out.println("Print Interface");
	}

}
