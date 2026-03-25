package utilities;

import org.testng.annotations.DataProvider;

public class LognDataProvider {
	@DataProvider(name="loginDataProvider")
	public Object[][] loginData() {
		return new Object[][] {
			{"Gurupavisthra","tcsds@123"},{"Pavitshra","youTubesd@232"}
		};
	}
	
	
}
