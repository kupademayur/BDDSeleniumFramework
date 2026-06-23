package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utilities.DriverFactory;
import utilities.ScreenshotUtil;

public class Hooks {
	
	@Before
	public void setup() {
		
		DriverFactory.initDriver();
		System.out.println("Browser Launched");
	}
	
	@After
	public void tearDown(Scenario scenario) {
		if (scenario.isFailed()) {
			
			ScreenshotUtil.captureScreenshot(scenario.getName());
			
			System.out.println("Screenshot Captured");
		}
		
		DriverFactory.quitDriver();
		
		System.out.println("Browser Closed");
	}

}
