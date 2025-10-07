package day1;

import org.testng.annotations.Test;

public class testngExamples 
{
	@Test (priority = 2)
	void sampletest1()
	{
		System.out.println("Test case 1");
	}
	
	@Test (priority = 0)
	void sampletest2()
	{
		System.out.println("Test case 2");
	}
	
	@Test (priority = 1)
	void sampletest3()
	{
		System.out.println("Test case 3");
	}
	
	@Test (invocationCount = 5)
	void sampletest4()
	{
		System.out.println("Test case 4");
	}
	
}

// Here invocationCount is used to print the same test case repitedly.
// TestNG is one the framework to made your one of the work more easier.
// This Perticular @Test annotation is going to help you to define them as separate test cases.
//TestNG and DataDriven are most used frameworks. Framework is the set of rules. While we are doing the functional testing we use Scrum Framework. TestNG Stands for Next Generation. 
//In TestNG we don't need main method like Public Static void main, these are defined with annotations
