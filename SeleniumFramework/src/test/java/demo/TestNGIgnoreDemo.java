package demo;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class TestNGIgnoreDemo {
	
	@Test
	@Ignore
	public void test1() {
		System.out.println("I am inside Test1");
	}
	@Test
	public void test2() {
		System.out.println("I am inside Test2");
	}
	@Ignore
	@Test
	public void test3() {
		System.out.println("I am inside Test3");
	}
	@Test
	public void test4() {
		System.out.println("I am inside Test4");
	}

}
