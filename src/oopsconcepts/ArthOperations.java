package oopsconcepts;

public class ArthOperations 
{
	
	public ArthOperations()
	{
		int a  =40;
		int b = 50;
		int c = a+b;
		System.out.println("constructor's sum of a&b: " + c);
		
	}
	
	public ArthOperations(int a, int b)
	{
		int c = a+b;
		System.out.println("constructor's addition of 2 numbers: " + c);
	}

	public ArthOperations(int a, float b)
	{
		float c = a+b;
		System.out.println("constructor's addition of 2 numbers: " + c);
	}

	public int  sum()
	{
		int a  =40;
		int b = 50;
		int c = a+b;
		//System.out.println("sum of a&b: " + c);
		
		//String d = "Java";
		
		return c;
	}
	
	public int addition(int a, int b)
	{
		int c = a+b;
		System.out.println("addition of 2 numbers: " + c);
		return c;
	}
	
	
	
	
	//30+40+50
	
	public static void main(String[] args) 
	{
		ArthOperations ao1 = new ArthOperations();
		ArthOperations ao2 = new ArthOperations(30, 40);
		
		int x = ao2.sum();
		System.out.println(x);
		
		
		int y = ao1.addition(30, 40);
		ao2.addition(y, 50);
		
		DemoEncap de = new DemoEncap();
		
		System.out.println(de.getName());
		System.out.println(de.getAge());
		
	}
	
}
