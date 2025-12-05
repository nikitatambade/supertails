package pages;
 
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
 
import java.util.List;
 
public class HomePage {
 
    WebDriver driver;

    public boolean isBrandsInFocusVisible() {
        return driver.findElement(By.xpath("//div[@class='section-header__title-iscDebutda' and normalize-space()='Brands in focus']")).isDisplayed();
    }

    public boolean isEverydayEssentialsVisible() {
        return driver.findElement(By.xpath("//div[@class='section-header__title-isceveryday' and normalize-space()='Everyday essentials']")).isDisplayed();
    }

   

    

    // ======== LOCATORS ========
    By logo = By.xpath("//img[contains(@alt,'Supertails')]");
    By searchBox = By.id("search");
    By cartIcon = By.xpath("//a[contains(@href,'cart')]");
    By profileIcon = By.xpath("//div[contains(@class,'profile') or contains(@class,'userName')]");
    By menuCategories = By.xpath("//nav//a");
    By banners = By.xpath("//img[contains(@class,'banner') or contains(@alt,'banner')]");
    By topDeals = By.xpath("//h2[contains(text(),'Deals') or contains(text(),'Offer')]");
    By footerLinks = By.xpath("//footer//a");
    By socialIcons = By.xpath("//footer//a[contains(@href,'facebook') or contains(@href,'instagram') or contains(@href,'youtube')]");
 
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }
 
    // ======== ACTION METHODS ========
 
    public boolean isLogoDisplayed() {
        return driver.findElement(logo).isDisplayed();
    }
 
    public boolean isSearchBoxDisplayed() {
        return driver.findElement(searchBox).isDisplayed();
    }
 
    public void enterSearchText(String text) {
        driver.findElement(searchBox).sendKeys(text);
    }
 
    public boolean isCartIconVisible() {
        return driver.findElement(cartIcon).isDisplayed();
    }
 
    public boolean isProfileIconVisible() {
        return driver.findElement(profileIcon).isDisplayed();
    }
 
    public int getMenuCategoriesCount() {
        List<WebElement> list = driver.findElements(menuCategories);
        return list.size();
    }
 
    public int getBannerCount() {
        List<WebElement> list = driver.findElements(banners);
        return list.size();
    }
 
    public boolean isTopDealsSectionDisplayed() {
        List<WebElement> list = driver.findElements(topDeals);
        return list.size() > 0;
    }
 
    public int getFooterLinksCount() {
        return driver.findElements(footerLinks).size();
    }
 
    public int getSocialIconsCount() {
        return driver.findElements(socialIcons).size();
    }

	public void clickAddToCart() {
		// TODO Auto-generated method stub
		
	}
}
 