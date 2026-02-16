package prg2_b1;

import org.testng.Assert;
import org.testng.annotations.Test;
public class resultTest {
	@Test
	public void testOdd()
	{
		Assert.assertEquals(EvenOdd.display(5), "odd");
	}
	
	@Test
	public void testEven()
	{
		Assert.assertEquals(EvenOdd.display(4), "even");
	}
	
	@Test
	public void testZero()
	{
		Assert.assertEquals(EvenOdd.display(0), "zero");
	}
}


