package features;

import java.util.ArrayList;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import io.cucumber.java.en.*;

public class Step_defination {
	ChromeDriver driver;
	//********************************************OPEN THE BROWSER--CODE********************************************
	@Test
	@Then("open browser")
	public void OpenBrower()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		Project_O_M pom=new Project_O_M(driver);
		pom.hard();
	}
	//********************************************OPEN THE WEBSITE--CODE********************************************
	@Test
	@Then("open the website")
	public void LaunchWebsite()
	{
		driver.get("https://www.flipkart.com/");
		Project_O_M pom=new Project_O_M(driver);
		pom.hard();
	}
	//********************************************ATLEAST FIVE LETTERS SEARCH--CODE********************************************
	//********************************************HERE--DATA --TAKEN BY SQL--DATABASE********************************************
	@When("search{string}atlest five letters")
	public void  Searchtext(String data)
	{
		Project_O_M pom=new Project_O_M(driver);
//		pom.Search(data);
		pom.hard();
		sqlData sql=new sqlData();
		ArrayList <String> sdata=sql.DataSql();
		pom.Search(sdata.get(0));
	}
	//********************************************ATLEAST SEARCH FOUR LETTERS********************************************
	//********************************************HERE DATA TAKEN BY API********************************************
	@When("search{string}atlest four letters")
	public void FourLetters(String data)
	{
		Project_O_M pom=new Project_O_M(driver);
		pom.hard();
		ApiData api=new ApiData();
		pom.Search(api.Apidata());
		int charcount = data.length();//THESE IS FOR COUNTING LENGTH
		if(charcount==5)
		{
			System.out.println("valid");
		}
		else {
			System.out.println("INvalid");
		}
	}
	//********************************************SEARCH BUTTON --CODE********************************************
	@And("click the search button")
	public void searchclick()
	{
		Project_O_M pom=new Project_O_M(driver);
		pom.hard();
		pom.ClickButton();
		
	}
	//********************************************SHOWING OF *OF*--CODE********************************************
	@Then("showing of the list")
	public void ResultShowing()
	{
		Project_O_M pom=new Project_O_M(driver);
		pom.hard();
		String result=pom.Result();
		if(result.contains("Showing")) {
			System.out.println("showing Displayed");
		}
		else {
			System.out.println("showing Not Displayed");
		}
	}
	//********************************************CHARACTERS IMPLEMENT CODE--********************************************
	//********************************************CHARACTERS TAKEN BY FEATURES FILE********************************************
	@When("search{string}special characters search")
	public void SpecialCharacter(String data)
	{
		Project_O_M pom=new Project_O_M(driver);
		pom.hard();
		 pom.Characters(data);
		
		for(int i=0;i<data.length();i++) {
			char ch = data.charAt(i);
			if(!(ch>='a'&&ch<='z')||!(ch>='A'&&ch<='Z')){
					System.out.println("In valid");
			}else {
				System.out.println(" valid");
			}
		}
	}
	//********************************************CLOSE THE BROWSER--END--********************************************
	@Then("close the Browser")
	public void closeBrowser() {
		driver.quit();
	}
}
