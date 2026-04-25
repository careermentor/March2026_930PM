package secondpkg;

import firstpkg.FirstClass;

public class Calculation 
{
	
	
	public boolean evenodd(int num)
	{
		if(num%2==0)
		{
			return true;
			//System.out.println("this is even number");
		}
		
		else
		{
			return false;
			//System.out.println("this is odd number");
		}
	}
	
	
	
	
	

	//global variable
	int a =20;
	
	int b = 30;
	
	
	
	public void sum()
	{
		//local variable
		int a  =40;
		
		System.out.println(a);
		
		a=90;
		
		System.out.println(a);
		
		int b = 50;
		int c = a+b;
		System.out.println(c);
	}
	
	public void subs()
	{
		a = 70;
		int c = a-b;
		System.out.println(c);
	}
	
	
	public static void main(String[] args) 
	{
		Calculation cal = new Calculation();
		boolean x = cal.evenodd(5);
		System.out.println(x);
		cal.sum();
		
		/*
		System.out.println(cal.a); //20
		
		cal.sum();
		//cal.subs();
		
		System.out.println(cal.a); //70
		
		System.out.println(" --------   -------- ");
		
		FirstClass abc = new FirstClass();
		
		abc.printvalues();
		

		abc.meth2();
		
		System.out.println(abc.e);
		*/
	}
	
}
