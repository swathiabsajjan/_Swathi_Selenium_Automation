package JavaProjectPackage.Class_Assignments;

public class Class_Variable 
{
	int accno;
	String acctype;
	String accname;
	
	void details(int accno, String acctype, String accname)
	{
		this.accno = accno;
		this.acctype = acctype;
		this.accname = accname;
	}
	
	void diplay()
	{
		System.out.println(accno);
		System.out.println(acctype);
		System.out.println(accname);
		
	}

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		Class_Variable CV = new Class_Variable();
		CV.details(12345, "Savings", "Swathi");
		CV.diplay();
	}

}
