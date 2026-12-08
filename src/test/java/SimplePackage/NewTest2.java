package SimplePackage;

import org.testng.annotations.Test;
import org.testng.annotations.AfterTest;

public class NewTest2 {
  @Test
  public void f() {
	  System.out.println("This is newTest2");
  }
  @AfterTest
  public void afterTest() {
	  
	  System.out.println("This is After Test");
  }

}
