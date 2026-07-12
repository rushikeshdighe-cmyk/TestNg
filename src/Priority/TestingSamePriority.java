package Priority;

import org.testng.annotations.Test;

public class TestingSamePriority {
	
	@Test(priority=6)
	public void C_Method() {
		System.out.println("Method C");
	}
	
	@Test(priority=9)
	public void B_Method() {
		System.out.println("Method B");
	}
	
	@Test(priority=6)
	public void A_Method() {
		System.out.println("Method A");
	}
	
	@Test(priority=0)
	public void E_Method() {
		System.out.println("Method E");
	}
	
	@Test(priority=3)
	public void D_Method() {
		System.out.println("Method D");
	}

}
