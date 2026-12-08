package SimplePackage;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;

public class NewTest {
  @Test
  public void f() {
	  
	  System.out.println("This is New Test1");
  }
  
  
  @BeforeTest
  public void beforeTest() {
	  System.out.println("This is Before test");
  }
  
  

}
