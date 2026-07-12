package Priority;

import org.testng.annotations.Test;

public class ComboPriorityNonPriority {

	@Test
	public void C_method(){
		System.out.println("I'm in method C");
		}
		
	@Test
	public void B_method(){
		System.out.println("I'm in method B");
		}
		
	@Test(priority=0)
	public void A_method(){
		System.out.println("I'm in method A");
		}
	
	@Test(priority=6)
	public void E_method(){
		System.out.println("I'm in method E");
		}
	
	@Test(priority=0)
	public void D_method(){
		System.out.println("I'm in method D");
		}
		
		
		
}
