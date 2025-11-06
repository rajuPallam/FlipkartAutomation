package features;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Project_O_M {
	ChromeDriver driver;//********************************************GLOBAL-CREATING ********************************************
	private By search ;
	private By search1;
	private By result;
	//********************************************PROPERTIES FILE CONNECTING HERE********************************************
	public void hard() {
	
		try {
		Properties pp = new Properties ();
		FileInputStream fs=new FileInputStream("C:\\Users\\venu8\\eclipse-workspace\\Project\\src\\main\\java\\features\\HardCode.properties");
		pp.load(fs);
		search =By.xpath(pp.getProperty("searchxpath"));
		search1=By.xpath(pp.getProperty("clickxpath"));
		result=By.xpath(pp.getProperty("resultxpath"));
		}catch(Exception ee) {}
	}
	//********************************************CREATING CONSTRUCTOR FOR MAIN METHOD********************************************
	public Project_O_M(ChromeDriver driver)
	{
//	 driver=new ChromeDriver();
	 this.driver=driver;
	
	}
	//********************************************SELENIUM IMPLEMENTING ********************************************
	public void Search(String data) {
		WebElement we=driver.findElement(search);
		we.sendKeys(data);
		
	}
	
	public void Characters(String data) {
		WebElement we=driver.findElement(search);
		we.sendKeys(data);
	}
	
	public void ClickButton() {
		WebElement we=driver.findElement(search1);
		we.click();
	}
	public String Result()
	{
		WebElement we = driver.findElement(result);
		return we.getText();
	}
}




