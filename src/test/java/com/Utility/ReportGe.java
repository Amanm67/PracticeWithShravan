package com.Utility;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ReportGe implements ITestListener {
	
	
	public void onTestSuccess(ITestResult result) {
	    System.out.println(result.getTestName());
	    try {
			ScreenShot.getScreenshot();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	  }

	  /**
	   * Invoked each time a test fails.
	   *
	   * @param result <code>ITestResult</code> containing information about the run test
	   * @see ITestResult#FAILURE
	   */
	  public void onTestFailure(ITestResult result) {
		 
	    // not implemented
	  }
	  public void onFinish(ITestContext context) {
		  
		  }

}
