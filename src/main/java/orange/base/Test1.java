package orange.base;

import org.testng.annotations.Test;

public class Test1 extends Baseclass {
	
	
//	@Test
//	public void m () {
//	String a=	driver.getTitle() ;
//	assert a.equals("OrangeHRM");
//	System.out.println("Good");
//		
//	}
	@Test
	public void m () {
	    String a = driver.getTitle();
	    assert a.equals("OrangeHRM");
	    System.out.println("Good");
	}


}
