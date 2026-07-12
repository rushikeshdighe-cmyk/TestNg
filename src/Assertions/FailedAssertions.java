package Assertions;

import org.testng.Assert;
import org.testng.annotations.Test;

public class FailedAssertions {
	
	@Test
	public void TestOne() {
		Assert.assertTrue(false, "Assert Failed as the actual condition is False");
	}
	
	@Test
	public void TestTwo() {
		Assert.assertFalse(true, "Assert Failed as the actual condition is True");
	}
	
	@Test
	public void TestThree() {
		String S=null;
		Assert.assertNotNull(S, "ssert Failed as the String is Null");
	}
	
	@Test
	public void TestFour() {
		String S="Krishna";
		Assert.assertNull(S, "Assert Failed as the String is NOT NULL");
	}
	
	@Test
	public void TestFive() {
		String S1="Krishna";
		String S2="Sarika";
		Assert.assertEquals(S1, S2,"Assert Failed as the two string are NOT EQUAL");
	}
	
	@Test
	public void TesSix() {
		String S1="Krishna";
		String S2="Krishna";
		Assert.assertNotEquals(S2, S1, "Assert Failed as the two string are EQUAL");
	}

}
