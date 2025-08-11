package testcase;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import base.BaseTest;
import utilities.ReadXLData;

public class MyFirstTestFW extends BaseTest {

	@Test(dataProviderClass=ReadXLData.class, dataProvider="bvtdata")

	public static void loginTest(String username, String password) throws InterruptedException {

		driver.findElement(By.linkText(loc.getProperty("signin_link"))).click();
		Thread.sleep(2000);
		driver.findElement(By.id(loc.getProperty("email_field"))).sendKeys(username);
		driver.findElement(By.xpath(loc.getProperty("next_button"))).click();
		Thread.sleep(6000);
		driver.findElement(By.id(loc.getProperty("password"))).sendKeys(password);
		//Thread.sleep(3000);
		//driver.findElement(By.id(loc.getProperty("next_button_afterpassword"))).click();
		

	}

	public static void main(String[] args) {

	} 

}
