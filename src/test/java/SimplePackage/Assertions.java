package SimplePackage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Assertions {
	
	@Test
	void assertions() {
		String exp="Shri";
	    String act="Shri";
	    Assert.assertEquals(exp, act);
	}
    
    
    
}
