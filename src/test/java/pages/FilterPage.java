package pages;
 
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import java.time.Duration;
 
	public class FilterPage {
 
	    private WebDriver driver;
	    private WebDriverWait wait;
 
	    public FilterPage(WebDriver driver) {
	        this.driver = driver;
	        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    }
 
	    // FILTER LOCATORS
 
 
	    // Pet Type Filter (Cats)
	    private By petTypeCats = By.xpath("//button[@data-id='Cats']");
 
	    // Pet Type Filter (Dogs)
	    private By petTypeDogs = By.xpath("//button[@data-id='Dogs']");
 
 
	    // METHODS
 
	    public void applyCatFilter() {
	        wait.until(ExpectedConditions.elementToBeClickable(petTypeCats)).click();
	        System.out.println("Pet Type Filter Applied: Cats");
	    }
 
 
 
	    public void applyDogFilter() {
	        wait.until(ExpectedConditions.visibilityOfElementLocated(petTypeDogs));
	        wait.until(ExpectedConditions.elementToBeClickable(petTypeDogs)).click();
	        System.out.println("Pet Type Filter Applied: Dogs");
	    }
 
 
	}
 