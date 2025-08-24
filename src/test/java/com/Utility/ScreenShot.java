package com.Utility;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.TestCase.BaseClass;

public class ScreenShot extends BaseClass {
	public static void getScreenshot() throws IOException {
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File desti=new File("C:\\JavaProject\\ShravanFrameWork\\Folder\\test.png");
		FileUtils.copyFile(src, desti);
		
	}

}
