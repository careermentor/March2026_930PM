package firstpkg;

 public class FirstClass
{

	static int a=10;
	static float b = 10.5f;
	static char c = 'X';
	static boolean d = true;
	
	public static String e = "Java";
	
	 public static void printvalues()
	{
		
		System.out.println(a);  
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
		System.out.println(e);
		
	}
	
	 public void meth2()
	{
		System.out.println("this is test");
	}
	
	
	

public static void main(String[] args)
{
	FirstClass abc = new FirstClass();
	
	FirstClass.printvalues();
	

	abc.meth2();
	
	//System.out.println(abc.e);
	
	//SecondClass sc = new SecondClass();
	//sc.main(args);
	
	
	
	
}

}