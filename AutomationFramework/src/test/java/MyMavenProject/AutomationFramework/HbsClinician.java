package MyMavenProject.AutomationFramework;



import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;


public class HbsClinician {
	public static <ExtentHtmlReporter> void main(String[] args) throws Throwable {
		
		 // start reporters
     ExtentReports extentreports = new ExtentReports();
 ExtentSparkReporter sparkReporter = new ExtentSparkReporter("C:\\Users\\HP\\git\\repositoryGolfrApp\\Maven_project_demo\\report.html");
   extentreports.attachReporter(sparkReporter);
   ExtentTest test1 = extentreports.createTest("test 1");
   test1.pass("This is passed");
   
   ExtentTest test2 = extentreports.createTest("test 2");
   test2.pass("This is failed");
   
   extentreports.createTest("Test 3").skip("This is skipped");
   
   ExtentTest test = extentreports.createTest("This is a test to validate Hbs Admin App functionality");
   test.pass("This is passed");

	//public static void main(String[] args) {
		
			System.setProperty("Webdriver.chrome.driver", "C:\\Users\\HP\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
			
			//Create a new instance of the chromeDriver
		    WebDriver driver = new ChromeDriver();
		    ////Maximizes the browser window
			driver.manage().window().maximize();
			test.log(Status.INFO, "Starting Test Case");
			
	        driver.get("https://hbs.myjourney36.com/apps/view/hbsclinician");
	        Thread.sleep(2000);
	        
	      //login to the application page with invalid user id and password
	        
	        WebElement uid = driver.findElement(By.xpath("//input[@id='username']"));
			uid.sendKeys("Ipsita995@gmail.com");
			test.pass("Entered invalid user id");
			 Thread.sleep(2000);
			WebElement pwd = driver.findElement(By.xpath("//input[@id='password']"));
			pwd.sendKeys("App36#345");
			test.pass("Entered invalid password");
			 Thread.sleep(2000);			 
		WebElement sub = driver.findElement(By.xpath("//button[@id='loginBtn']"));
		 sub.click();
		 test.pass("Clicked on submit button"); 
		 Thread.sleep(3000);
	        
	      //login to the application page with valid user id and password
		 
	        WebElement uid1 = driver.findElement(By.xpath("//input[@id='username']"));
	        uid1.clear();
			uid1.sendKeys("andrew.clark@demo.com");
			test.pass("Entered valid user id");
			 Thread.sleep(2000);			 
			WebElement pwd1 = driver.findElement(By.xpath("//input[@id='password']"));
			pwd1.clear();
			pwd1.sendKeys("App36#123");
			test.pass("Entered valid password");
			 Thread.sleep(2000);			 
		WebElement sub1 = driver.findElement(By.xpath("//button[@id='loginBtn']"));
		 sub1.click();
		 test.pass("Clicked on submit button"); 
		 Thread.sleep(2000);
		 
		 WebElement menu = driver.findElement(By.xpath("//div[@class='menuicon']"));
		 menu.click();
		 
		 //click on MY Application
		 WebElement app = driver.findElement(By.xpath("//a[@href='/hbsclinician/my-application']"));
		 Thread.sleep(2000);
		 app.click();
		 test.pass("Clicked on MyApplication from amin menu");
		  Thread.sleep(3000);
		  
	        
	 //go inside iframes
		  
		 //iframe1
		 WebElement iFrame1 = driver.findElement(By.xpath("//iframe[@src='https://hbs.myjourney36.com/flowviewer/?hideTopBand=true&flowId=68d667c0d610c2627a8de10f&contactId=4539&recordId=54']"));
	      driver.switchTo().frame(iFrame1);               
	      System.out.println("switched to iframe1");
	      Thread.sleep(3000);                                       
		 
		 //iframe2
	      WebElement iFrame2 = driver.findElement(By.xpath("//iframe[@src='https://hbs.myjourney36.com/pd/pages/secure/68cc1ca02f2a753abfe5d466/?fully_load=true&partly_load=false&Ptid=68cbc78e84c610904e7a8a72&Value=54&_mode=&PValue=54&']"));
	      driver.switchTo().frame(iFrame2);               
	      System.out.println("switched to iframe2");
	      Thread.sleep(3000);
		 
		 //iframe3
		 WebElement iFrame3 = driver.findElement(By.xpath("//iframe[@name='form_frame_68cbff5e2f2a753abfe5cdcb']"));
		   driver.switchTo().frame(iFrame3);
	      System.out.println("switched to iFrame3");        
	      Thread.sleep(3000);
	      	      
	      //click on title and select from dropdown
	      
	      WebElement titleInput = driver.findElement(By.xpath("//input[@placeholder='Select Title']"));
	      titleInput.click();
	      titleInput.sendKeys("Miss");
	      Thread.sleep(2000);
	      titleInput.sendKeys(Keys.ARROW_DOWN); 
	      titleInput.sendKeys(Keys.ENTER);
	      System.out.println("Title input selected successfully");
	      test.pass("Clicked on title and select from dropdown");
	           
	      // click and type first name
	      
	      WebElement name = driver.findElement(By.xpath("//input[@id='hbsUKNormValidation' and @placeholder='Enter Your First Name']"));
	      name.clear();
	      name.sendKeys("Ipsita");
	      System.out.println("entered first name");
	      test.pass("Clicked and typed first name");
	      Thread.sleep(3000);
	      
	      //type last name
	      WebElement lname = driver.findElement(By.xpath("//input[@placeholder='Enter Your Last Name']"));
	      lname.clear();
	      lname.sendKeys("Behera");
	      System.out.println("entered last name");
	      test.pass("Clicked and typed first name");
	      Thread.sleep(3000);
	      
	      //type date of birth
	      WebElement dob = driver.findElement(By.xpath("//input[@placeholder='Enter Your Date of Birth']"));
	      dob.click();
	      dob.sendKeys("30-09-2007");
	      System.out.println("entered date of birth");
	      test.pass("selected date of birth");
	      Thread.sleep(3000);
	      
	      //enter country
	      WebElement option = driver.findElement(By.xpath("//input[@id='nationalityfield_15']"));
	      option.click();
	      option.sendKeys("Australia");
	      option.sendKeys(Keys.ARROW_DOWN);
	      option.sendKeys(Keys.ENTER);
	      System.out.println("entered country");
	      test.pass("entered country"); 
          Thread.sleep(2000);
          
          //enter country code for mobile number 
          WebElement code = driver.findElement(By.xpath("//div[@class='iti__selected-country-primary']"));
          code.click();
          Thread.sleep(2000);
          WebElement search = driver.findElement(By.xpath("//input[@class='iti__search-input']"));
          search.sendKeys("Australia");
          Thread.sleep(2000);
          search.sendKeys(Keys.ENTER);
          test.pass("entered country name from dropdown");
          
          //enter mobile number
          WebElement numb = driver.findElement(By.xpath("//input[@id='mobile']"));
          numb.click();
          numb.clear();
          numb.sendKeys("123456808");
          System.out.println("entered mobile number");
          test.pass("entered valid mobile number");
          Thread.sleep(2000);
          
          //select gender
          WebElement gender = driver.findElement(By.xpath("//input[@id='genderfield_13']"));
          gender.click();
          //gender.clear();
          gender.sendKeys("Female");
          Thread.sleep(2000);
          gender.sendKeys(Keys.ARROW_DOWN);
          gender.sendKeys(Keys.ENTER);
          System.out.println("entered gender");
          test.pass("selected gender");         
          Thread.sleep(2000);
          
         // Switch back to main content if needed
          driver.switchTo().defaultContent();
          Thread.sleep(2000);
          driver.switchTo().frame(iFrame1);  
          Thread.sleep(2000);
          
	      //click on save and continue button
	      WebElement save = driver.findElement(By.xpath("//div[@class='button_label_j36' and text()='Save & Continue to Skills']"));
	      save.click();
	      System.out.println("page is saved");
	      test.pass("save and continue button is clicked");
	      Thread.sleep(2000);
	      
	      // Switch back to main content if needed
          driver.switchTo().defaultContent();
          Thread.sleep(2000);
	      
	      //iframe4
	      WebElement iFrame4 = driver.findElement(By.xpath("//iframe[@src='https://hbs.myjourney36.com/flowviewer/?hideTopBand=true&flowId=68d667c0d610c2627a8de10f&contactId=4539&recordId=54']"));
		   driver.switchTo().frame(iFrame4);
	      System.out.println("switched to iFrame4");       
	      Thread.sleep(2000);
	      
	      //iframe5
	      WebElement iFrame5 = driver.findElement(By.xpath("//iframe[@src='https://hbs.myjourney36.com/pd/pages/secure/68cc204d2f2a753abfe5d5f5/?fully_load=true&partly_load=false&Ptid=68cc224284c610904e7ad475&Value=32&"
	      		+ "_mode=&SkillId=32&clinicianProfileId=54&contactId=4539&']"));
		   driver.switchTo().frame(iFrame5);
	      System.out.println("switched to iFrame5");        
	      Thread.sleep(2000);
	      
	      //iframe6
	      WebElement iFrame6 = driver.findElement(By.xpath("//iframe[@src='//hbs.myjourney36.com/pd/forms/viewer/68cc2f212f2a753abfe5de67/create/?hideTopBand=true&ver=&ully_load=true&partly_load=false&Ptid=68cc224284c610904e"
	      		+ "7ad475&Value=32&_mode=&SkillId=32&clinicianProfileId=54&contactId=4539']"));
		   driver.switchTo().frame(iFrame6);
	      System.out.println("switched to iFrame6");        
	      Thread.sleep(2000);
	      
	      
	      WebElement ctype = driver.findElement(By.xpath("//input[@placeholder='Select Clinician Type']"));
	      ctype.click();
	      ctype.sendKeys("Dermatology");
	      ctype.sendKeys(Keys.ARROW_DOWN);
	      ctype.sendKeys(Keys.ENTER);
	      System.out.println("clinician type is selected from dropdown options");
	      test.pass("selected clinician type from the dropdown options");
	      Thread.sleep(2000);
	      
	      WebElement speciality = driver.findElement(By.xpath("//input[@id='specialtyfield_20']"));
	      speciality.click();
	      speciality.sendKeys("Cardio-thoracic surgery");
	      speciality.sendKeys(Keys.ARROW_DOWN);
	      speciality.sendKeys(Keys.ENTER);
	      System.out.println("speciality is selected from dropdown options");
	      test.pass("Selected speciality from dropdown");
	      Thread.sleep(2000);
	      
	      
	      WebElement subspeciality = driver.findElement(By.xpath("//select[@id='idHBSSubSpeciality']"));
	      subspeciality.click();
	      subspeciality.sendKeys("Pre-hospital emergency medicine");
	      subspeciality.sendKeys(Keys.ARROW_DOWN);
	      subspeciality.sendKeys(Keys.ENTER);
	      System.out.println("subspecialities is selected from dropdown options");
	      test.pass("Selected sub-speciality from dropdown");
	      Thread.sleep(2000);
	      
	      WebElement yearspeciality = driver.findElement(By.xpath("//select[@class='custom-dropdown yearInSpecialities']"));
	      yearspeciality.click();
	      Thread.sleep(2000);
	      yearspeciality.sendKeys("16-20");
	      yearspeciality.sendKeys(Keys.ARROW_DOWN);
	      yearspeciality.sendKeys(Keys.ENTER);
	      System.out.println("year of speciality is selected from dropdown options");
	      test.pass("Selected year in speciality from dropdown");
	      Thread.sleep(2000);
	      
	  
	     // Switch back to main content if needed
	          driver.switchTo().defaultContent();
	          Thread.sleep(2000);
	          
	     //switch to iframe1
	          driver.switchTo().frame(iFrame1);  
	          Thread.sleep(2000);

	    //click on save and continue to experience button
	      WebElement saveskills = driver.findElement(By.xpath("//div[@class='button_label_j36' and text()='Save & Continue to Experience']"));
	      saveskills.click();
	      System.out.println("skills page is saved");
	      test.pass("Clicked on save and continue to experience button");
	      Thread.sleep(2000);
	      
	      // Switch back to main content if needed
          driver.switchTo().defaultContent();
          Thread.sleep(2000);
          
 
          driver.switchTo().frame(iFrame4);
	      System.out.println("switched to iFrame4");        
	      Thread.sleep(2000);
	      
	      WebElement iFrame8 = driver.findElement(By.xpath("//iframe[@src='https://hbs.myjourney36.com/pd/pages/secure/68d181932f2a753abfe6d044/?fully_load=true&partly_load=false&Ptid=68cc224284c610904e7ad475&Value=32&P"
	      		+ "Value=32&contactId=4539&clinicianProfileId=54&clinicianSkillsId=32&SkillId=32&']"));
		   driver.switchTo().frame(iFrame8);
	      System.out.println("switched to iFrame8");        
	      Thread.sleep(3000);
          
          //fill your experience page
          WebElement exp = driver.findElement(By.xpath("//input[@id='location']"));
          exp.click();
	      exp.clear();
	      exp.sendKeys("Stratford");
	      test.pass("Entered the location in your experience page");
	      Thread.sleep(2000);
	      
          WebElement exprole = driver.findElement(By.xpath("//input[@id='experienceRole']"));
          exprole.clear();
          exprole.sendKeys("Doctor");
          test.pass("Entered the role");
          Thread.sleep(2000);
          
          WebElement position = driver.findElement(By.xpath("//textarea[@id='position-description']"));
          position.clear();
          position.sendKeys("A cardiologist is a medical doctor who specializes in diagnosing, treating, and preventing diseases and disorders of the heart and blood vessels. They are experts in managing conditions "
          		+ "such as coronary artery disease, heart failure, arrhythmias, high blood pressure, and congenital heart defects.");
          test.pass("Entered the position description");
          Thread.sleep(2000);

          //click on orange colour save button
          WebElement save1 = driver.findElement(By.xpath("//button[@id='saveExperience']"));
          save1.click();
          Thread.sleep(2000);
          
 	     // Switch back to main content if needed
 	          driver.switchTo().defaultContent();
 	          Thread.sleep(2000);
 	          
 	     //switch to iframe1
 	          driver.switchTo().frame(iFrame1);  
 	          Thread.sleep(2000);    

    //click on save and continue to Review button
      WebElement saveexp = driver.findElement(By.xpath("//div[contains(text(), 'Save & Continue to Review')]"));
      saveexp.click();
      System.out.println("experience page is saved");
      test.pass("clicked on save and continue to Review button");
      Thread.sleep(2000);
      
      // Switch back to main content if needed
      driver.switchTo().defaultContent();
      Thread.sleep(2000);
      
      //switch to iframes
      
      WebElement FrameL1 = driver.findElement(By.xpath("//iframe[@src='https://hbs.myjourney36.com/flowviewer/?hideTopBand=true&flowId=68d667c0d610c2627a8de10f&contactId=4539&recordId=54']"));
	   driver.switchTo().frame(FrameL1);                             
     System.out.println("switched to FrameL1");       
     Thread.sleep(2000);
     
     WebElement FrameL2 = driver.findElement(By.xpath("//iframe[@src='https://hbs.myjourney36.com/pd/pages/secure/68cc314e2f2a753abfe5e088/?fully_load=true&partly_load=false&Ptid=68cbc78e84c610904e7a8a72&Value=54&clinician"
     		+ "ProfileId=54&SkillId=32&contactId=4539&adminView=false&']"));
	   driver.switchTo().frame(FrameL2);
   System.out.println("switched to FrameL2");       
   Thread.sleep(2000);
      
      
      // Click on T&D checkbox
      WebElement chkbox = driver.findElement(By.xpath("//input[@type='checkbox']"));
      chkbox.click();
      System.out.println("checkbox is selected");
      test.pass("hbs terms and condition checkbox is clicked");
      
      // Switch back to main content if needed
       driver.switchTo().defaultContent();
       Thread.sleep(2000);
       
  //switch to iframe1
       driver.switchTo().frame(iFrame1);  
       Thread.sleep(2000);    
       
       //click on submit button
       WebElement submit = driver.findElement(By.xpath("//div[contains(text(), 'Submit Profile')]"));
       submit.click();
       System.out.println("Profile details is submitted");
       test.pass("click on submit button");
       Thread.sleep(2000); 
       
       // Switch back to main content if needed
       driver.switchTo().defaultContent();
       Thread.sleep(2000);
       
       //switch to inside frames 
       driver.switchTo().frame(FrameL1);
       Thread.sleep(2000);
       
       WebElement Framed1 = driver.findElement(By.xpath("//iframe[@src='https://hbs.myjourney36.com/pd/pages/secure/68d015142f2a753abfe694e9/?fully_load=true&partly_load=false&']"));
 	   driver.switchTo().frame(Framed1);
 	   Thread.sleep(2000);
       
       //Click on the link to Return to the dashboard                                                                                
      WebElement dashboard =  driver.findElement(By.xpath("//button[@id='hsbReturnDashboard']"));                                     
      dashboard.click();
      Thread.sleep(2000);
       
     
      
      driver.quit();
	  test.pass("Application is closed");
	     
      test.info("Test completed");
		 
		 
	     // calling flush writes everything to the log file
		  extentreports.flush();
			}
		}



	   
 
	     



