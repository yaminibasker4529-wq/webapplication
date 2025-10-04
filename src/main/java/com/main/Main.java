package com.main;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.driver.DriverSetup;

public class Main {
	
public String username = "nivinandy5";
public String accesskey = "a0gSjbPQZqMWttLhD7BCgkCOQKEtDauB6oZyjTuU1nptmireKg";
public String gridURL = "@hub.lambdatest.com/wd/hub";
boolean status = false;
private DriverSetup ds = new DriverSetup();

@Test
@Parameters({ "browser", "version", "platform" })
public void scenario1(String browser, String version, String platform) {
RemoteWebDriver driver = null;
driver = ds.startDriver(platform, browser, version, username, accesskey, gridURL);
driver.get("https://www.lambdatest.com/selenium-playground");
       driver.getPageSource();
       driver.findElement(By.xpath("//a[contains(text(),'Simple Form Demo')]")).click();
       String currentUrl = driver.getCurrentUrl();
       if(currentUrl.contains("simple-form-demo")) {
           System.out.println("URL validation passed!");
       } else {
           System.out.println("URL validation failed!");
       }
       String message = "Welcome to LambdaTest";
       WebElement messageTextBox = driver.findElement(By.id("user-message"));
       messageTextBox.sendKeys(message);
       
       driver.findElement(By.xpath("//button[@id='showInput']")).click();
       
       String displayedMessage = driver.findElement(By.xpath("//p[@id='message']")).getText();
     
       /* WebDriverWait wait = new WebDriverWait(driver, 10);
         WebElement displayedMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("message")));
       if(displayedMessage.getText().equals(message)) {
           System.out.println("Message validation passed!");
       } else {
           System.out.println("Message validation failed!");
       }*/
       
       Assert.assertEquals(message, displayedMessage);
       driver.quit();
}

@Test
@Parameters({ "browser", "version", "platform" })
public void scenario2(String browser, String version, String platform) {
RemoteWebDriver driver = null;
driver = ds.startDriver(platform, browser, version, username, accesskey, gridURL);
   
       driver.get("https://www.lambdatest.com/selenium-playground");
       driver.manage().window().maximize();
       driver.findElement(By.xpath("//a[contains(text(),'Drag & Drop Sliders')]")).click();
       WebElement sliderBar = driver.findElement(By.xpath("//*[@id='slider3']/div/input"));
       Actions sliderAction = new Actions(driver);
       sliderAction.dragAndDropBy(sliderBar, 215, 0).build().perform();
       int currentValue = Integer.parseInt(sliderBar.getAttribute("value"));
       if (currentValue == 95) {
           System.out.println("Slider validation passed!");
       } else {
           System.out.println("Slider validation failed!");
       }
       driver.quit();
}

@Test
@Parameters({ "browser", "version", "platform" })
public void scenario3(String browser, String version, String platform) {
RemoteWebDriver driver = null;
driver = ds.startDriver(platform, browser, version, username, accesskey, gridURL);
 driver.get("https://www.lambdatest.com/selenium-playground");
    driver.manage().window().maximize();
       WebElement inputFormSubmit = driver.findElement(By.xpath("//a[text()='Input Form Submit']"));
       inputFormSubmit.click();
        driver.getPageSource();
       WebElement submitButton = driver.findElement(By.xpath("(//button[@type='submit'])[2]"));
       ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,250)","");
       submitButton.click();
       
       String assertmessage = "Please fill in the fields.";
		String errormessage = driver.findElement(By.id("name")).getAttribute("validationMessage");
		SoftAssert softly = new SoftAssert();
		softly.assertEquals(assertmessage, errormessage);
		
       driver.findElement(By.id("name")).sendKeys("Prasanth");
       driver.findElement(By.id("inputEmail4")).sendKeys("prasanths@lambda.com");
       driver.findElement(By.id("inputPassword4")).sendKeys("prasanths@@");
       driver.findElement(By.id("company")).sendKeys("Lambda");
       driver.findElement(By.id("websitename")).sendKeys("Lambda.com");
       Select countryDropdown = new Select(driver.findElement(By.xpath("//*[@id=\"seleniumform\"]/div[3]/div[1]/select")));
       countryDropdown.selectByVisibleText("United States");
       driver.findElement(By.id("inputCity")).sendKeys("Palani");
       driver.findElement(By.id("inputAddress1")).sendKeys("123");
       driver.findElement(By.id("inputAddress2")).sendKeys("Village");
       driver.findElement(By.id("inputState")).sendKeys("TN");
       driver.findElement(By.id("inputZip")).sendKeys("12345");
       submitButton.click();
      
       /*WebElement successMessage = driver.findElement(By.xpath("//p[text()=\"Thanks for contacting us, we will get back to you shortly.\"]"));
       if (successMessage.getText().equals("Thanks for contacting us, we will get back to you shortly.")) {
           System.out.println("Success message displayed: Thanks for contacting us, we will get back to you shortly.");
       } else {
           System.out.println("Success message not displayed.");
       }
       */
       String Succesmessage = "Thanks for contacting us, we will get back to you shortly.";

		String displayedSmessage = driver.findElement(By.xpath("//p[@class='success-msg hidden']")).getText();
		Assert.assertEquals(Succesmessage, displayedSmessage);
		driver.quit();
}
}
