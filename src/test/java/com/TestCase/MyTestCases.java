package com.TestCase;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.PageClass.LoginPage;
import com.PageClass.MyInfo;
import com.Utility.ReportGe;
import com.Utility.RetryClass;
@Listeners(ReportGe.class)
public class MyTestCases extends BaseClass{
	
	
	LoginPage ip;
	
	@Test(priority=0, retryAnalyzer = RetryClass.class)
	public void verifyLoginwithvalidCredentials()
	{
		ip=new LoginPage(driver);
		ip.eneterusename("Admin");
		ip.eneterpass("admin123");
		ip.clicklogin();
		String actualTitle=driver.getTitle();
		String expectedT="OrangeHRM";
		Assert.assertEquals(actualTitle, expectedT, "Title not matched");
	}
	
	@Test(priority=1)
	public void verifyMyinfo() {
		MyInfo mf=new MyInfo(driver);
		mf.clicOnMyinfo();
		
	}
}
