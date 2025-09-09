package Testng_basics;

import org.testng.annotations.Test;

public class Groups_Example1 {
	
	@Test(groups = "Smoke")
	public void m1()
	{
		System.out.println("Smoke");
	}

	
	@Test(groups = "Regression")
	public void m2()
	{
		System.out.println("Regression");
	}

	
	
	@Test(groups = {"Smoke","Sanity"})
	public void m3()
	{
		System.out.println("Smoke and Sanity");
	}

	
	
	@Test(groups = "Sanity")
	public void m4()
	{
		System.out.println("Sanity");
	}

	
	
	@Test(groups = {"Smoke","Sanity","Regression"})
	public void m5()
	{
		System.out.println("Smoke, Sanity & Regression");
	}

	
	@Test(groups = "Regression")
	public void m6()
	{
		System.out.println("Regression");
	}

	
	
	@Test(groups = "Smoke")
	public void m7()
	{
		System.out.println("Smoke");
	}

	
	@Test(groups = {"Regression","Sanity"})
	public void m8()
	{
		System.out.println("Regression and Sanity");
	}

	
	@Test(groups = "Smoke")
	public void m9()
	{
		System.out.println("Smoke");
	}

	
	@Test(groups = "Regression")
	public void m10()
	{
		System.out.println("Regression");
	}

}
