package JavaProjectPackage;

class ABC
{
	void m1(int a) // over riding 
	{
		System.out.println(a);
	}
	void m2(int b) // over loading
	{
		System.out.println(b);
	}
}

class xyz extends ABC
{
	void m1(int a) // over riding 
	{
		System.out.println(a*a);
	}
	void m2(int a, int b) // over loading
	{
		System.out.println(a + b);
	}
}

public class Bothload_Ride 
{

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		xyz xy = new xyz();
		xy.m1(10);
		xy.m2(10);
		xy.m2(10, 20);
		
	}

}
// overriding can be achieved through inheritence