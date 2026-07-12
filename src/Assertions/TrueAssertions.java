package Assertions;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TrueAssertions {

	@Test
	public void Testone() {
		Assert.assertTrue(true, "Assert Failed as the actual condition is False");
	}
	
	@Test
	public void TestTwo() {
		Assert.assertFalse(false,"Assert Failed as the actual condition is True");
	}
	
	@Test
	public void TestThree() {
		String s="Krishna";
		Assert.assertNotNull(s, "Assert Failed as the String is Null");
	}
	
	@Test
	public void TestFour() {
		String s=null;
		Assert.assertNull(s, "Assert Failed as the String is NOT NUL");
	}
	
	@Test
	public void testFive() {
		String S1="Krishna";
		String S2="Krishna";
		Assert.assertEquals(S1, S2, "Assert Failed as the two string are NOT EQUAL");
		
	}
	
	@Test
	public void TestSix() {
		String s1 = "Krishna";
		String s2 = "Sarika";
		Assert.assertNotEquals(s1, s2, "Assert Failed as the two string are EQUAL");
		}
	}

