package MyMavenProject.AutomationFramework;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Golfr_Admin {
	public static void main(String[] args) {
		try {
			System.setProperty("Webdriver.chrome.driver", "C:\\Users\\HP\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
			
			//Create a new instance of the chromeDriver
		    WebDriver driver = new ChromeDriver();
		    ////Maximizes the browser window
			driver.manage().window().maximize();
			driver.get("https://golfr.myjourney36.com/apps/view/Golfr-Admin");
			WebElement uid = driver.findElement(By.xpath("//input[@id='username']"));
			uid.sendKeys("lakdawala.aamir@gmail.com");
			WebElement pwd = driver.findElement(By.xpath("//input[@id='password']"));
			pwd.sendKeys("App36#123");
		WebElement sub = driver.findElement(By.xpath("//button[@class='login_submit']"));
		 sub.click();
		 //going to inside frame
		 WebElement F1 = driver.findElement(By.xpath("//iframe[@name='app-viewer-ele-2072']"));
		 driver.switchTo().frame(F1); 
		 System.out.println("switched to frame1");
		 Thread.sleep(5000);
		 
		WebElement F2 = driver.findElement(By.xpath("//iframe[@src='https://golfr.myjourney36.com/pd/pages/secure/66f2bb4a78f30ccf740c4db5/?fully_load=true&partly_load=false&Ptid=66c70d7b49df198e0f5f65c4&Value=&societyIds=%5B16%5D&']"));
		driver.switchTo().frame(F2);
		System.out.println("switched to frame2");
		 Thread.sleep(5000);
		 
		 WebElement F3 = driver.findElement(By.xpath("//iframe[@name='grid_frame_66d078eda1e495543d4e0107']"));
		driver.switchTo().frame(F3);
		Thread.sleep(5000);
	   System.out.println("switched to frame3");
	   Thread.sleep(10000);
		 
		 WebElement edt = driver.findElement(By.xpath("//div[@class='action_buttons_upfront']"));
		 edt.click();
		 
		 //Click on Profile
			 WebElement pro = driver.findElement(By.xpath("//li[@class='styles_tab__tUz2t styles_active__kSShw ']"));
			 pro.click();

	
	}
catch( Exception e)
{
e.printStackTrace();
}finally {
}
}
}




