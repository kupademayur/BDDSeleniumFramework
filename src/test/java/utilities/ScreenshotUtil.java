package utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.google.common.io.Files;

public class ScreenshotUtil {
	
	public static String captureScreenshot(String scenarioName) {
		
		String timestamp =
				new SimpleDateFormat("yyyyMMdd_HHmmss")
				.format(new Date());
		
		String screenshotPath =
				"screenshots/" + scenarioName + "_"
				+ timestamp + ".png";
		
		File srcFile =
				((TakesScreenshot) DriverFactory.getDriver())
				.getScreenshotAs(OutputType.FILE);
		
		File destFile = new File(screenshotPath);
		
		try {
			Files.copy(srcFile, destFile);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return screenshotPath;
	}

}
