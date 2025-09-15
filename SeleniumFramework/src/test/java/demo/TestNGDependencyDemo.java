package demo;

import org.testng.annotations.Test;

public class TestNGDependencyDemo {
	
	@Test(dependsOnMethods = {"test2"}, priority = 1)
	public void test1() {
		System.out.println("This is test1");
	}
	@Test(dependsOnGroups = {"sanity1"})
	public void test2() {
		System.out.println("This is test2");
	}
	@Test(groups = {"sanity1"})
	public void test3() {
		System.out.println("This is test3");
	}
	@Test(groups = {"sanity1"})
	public void test4() {
		System.out.println("This is test4");
	}
	@Test
	public void test5() {
		System.out.println("This is test5");
	}
	

}
