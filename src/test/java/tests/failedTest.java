package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.baseClass;
import utilities.RetryAnalyser;

public class failedTest extends baseClass{

	@Test(retryAnalyzer = RetryAnalyser.class,groups = "regression")
	public void testFailed() {
		Assert.assertTrue(false);
	}
}
