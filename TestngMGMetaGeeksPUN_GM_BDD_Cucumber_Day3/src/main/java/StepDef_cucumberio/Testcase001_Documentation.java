package StepDef_cucumberio;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Testcase001_Documentation {
	WebDriver driver;
	@Given("the user must be in chrome browser")
	
	public void presetup() {
		driver=new ChromeDriver();
	}
    @Given("The user is in cucumberio home page")
    public void The_user_is_in_cucumberio_home_page() { 
    	driver.manage().window().maximize();
    	String baseURL="https://cucumber.io/";
    	driver.get(baseURL);
    }
    
    @When("The user clicks on Documentation link")
    public void The_user_clicks_on_Documentation_link() { 
    	WebElement docLink=driver.findElement(By.xpath("//*[contains(text(),'Documentation')]"));
    	docLink.click();
    	
    }
    
    @Then("The user can view the page content with what is cucumber")
    public void The_user_can_view_the_page_content_with_what_is_cucumber() throws InterruptedException { 
    	//WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
    	//Thread.sleep(2000);
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    	WebElement datastr=driver.findElement(By.xpath("//*[@id='what-is-cucumber']"));
    			String dataexp= datastr.getText();
    			System.out.println(dataexp);
    }
}
