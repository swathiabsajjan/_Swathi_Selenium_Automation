package JavaProjectPackage;

public class Array_Concept 
{

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		
		// One-Dimensional Array
		int a[] = {1,2,3,4,5,6}; //  only for rows
		
		//length of an array
		System.out.println(a.length);
		System.out.println(a[0]);
		System.out.println(a[2]);
		
		for(int g = 0; g < a.length; g++)
		{
			System.out.println(a[g]);
		}
		
		// Two-Deminsional Array
		int b[][] = {{100,200},{200,300},{300,400}};
		
		for(int i = 0; i<b.length; i++) // rows value
		{
			for(int j = 0; j<b[i].length; j++) // columns value
			{
				System.out.println(b[i][j]); // printing both values
			}
		}
	}

}
