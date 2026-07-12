package Priority;

import org.testng.annotations.Test;

public class NoPriority {
	
	@Test
	public void C_Method() {
		System.out.println("Method C");
	}
	
	@Test
	public void B_Method() {
		System.out.println("Method B");
	}
	
	@Test
	public void A_Method() {
		System.out.println("Method A");
	}
	
	@Test
	public void E_Method() {
		System.out.println("Method E");
	}
	
	@Test
	public void D_Method() {
		System.out.println("Method D");
	}

}
