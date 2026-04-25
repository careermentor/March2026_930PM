package oopsconcepts;

public class QA2 extends QA1
{

	final int x = 100;
	
	public void valuesX()
	{
		//x=400;
		
		final int x = 200;
		//x=300;
		System.out.println(x); //200
		
		System.out.println(this.x);
		
		System.out.println(super.x);
		
		super.sum(20, 30);
	}
	
	public void sum(int a, int b)
	{
		int c = a*a+b*b;
		System.out.println("sum of a&b:" + c);
	}
	
	public void subs(int a, int b)
	{
		int c = a-b;
		System.out.println("subs of a&b:" + c);
	}
	
	public static void main(String[] args) 
	{
	
		QA2 q2 = new QA2();
		
		q2.valuesX();
		
		q2.sum(20, 30);
		
		
		
		//q2.subs(30, 40);
		
		
		//QA1 q1 = new QA1();
		//q2.sum(20, 30);
		
		//System.out.println(q2.x);
		
	}

	
	public void qa1im() {
		System.out.println("QA1I Method");
		
	}
	
}
