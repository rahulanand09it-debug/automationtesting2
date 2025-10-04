package ExceptionHandlingDemo;

public class keyword2 extends keyworddemo {
	
	int a = 5;

	public void sleep ()
	{
		System.out.println("Person can sleep");
		
	
	}

	public void run() {
		System.out.println("Person can run");
	}

	public void display()
	{

		this.run(); // :- this keyword taker same class reference

		super.run(); // :- super :- super class refrence
	}	
	public static void main(String[] args)
	{
		keyworddemo k=new keyworddemo();
		k.display();
		
		}
	
	 

}
