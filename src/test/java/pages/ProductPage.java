package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
public class ProductPage {
    private WebDriver driver;
    private WebDriverWait wait;
    public ProductPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
    // Search box
    @FindBy(xpath = "//input[@id='mainfrm']")
    private WebElement searchBox;
    // First product from search results
    @FindBy(xpath = "(//a[@data-sku='8460176064750']//h2[contains(@class,'findify-components--cards--product__title')])[1]")
    private WebElement firstProduct;
    // Best offer button/option
    @FindBy(xpath = "//label[@for='ProductSelect-template--16703736905966__main-option-size-14kg+%282x7kg%29']//div[@class='variant-box-header']")
    private WebElement bestOfferBtn;
    // Delivery location input
    @FindBy(xpath = "//input[@id='pincode-numberInput']")
    private WebElement deliveryLocationInput;
    // Check delivery button
    @FindBy(xpath = "//span[@id='enterPinCodeSection_2' and text()='Check']")
    private WebElement checkDeliveryBtn;
    // Dynamic delivery date span
    @FindBy(xpath = "//span[@id='dynamicTime']")
    private WebElement deliveryDateSpan;
    // Delivery date input field
    @FindBy(xpath = "//input[@id='pincode-delivery-date']")
    private WebElement enterDeliveryDateInput;
    // Add to cart button
    @FindBy(xpath = "//button[span[contains(text(),'Add to Cart')]]")
    private WebElement addToCartBtn;
    @FindBy(xpath = "//span[normalize-space()='Go to Cart (1)']")
    private WebElement goToCartBtn;
 
    // Cart count
    @FindBy(xpath = "//span[contains(@class,'cart-count')]")
    private WebElement cartCount;
    @FindBy(xpath = "(//*[name()='svg'][@class='icon icon-minus'])[1]")
    private WebElement removeFromCartBtn;
 
    // ===== Methods =====
    public void searchProduct(String keyword) {
        wait.until(ExpectedConditions.visibilityOf(searchBox)).clear();
        searchBox.sendKeys(keyword);
        searchBox.submit();
    }
    public void clickFirstProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();
    }
    public void selectBestOffer() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(bestOfferBtn)).click();
        } catch (Exception ignored) {}
    }
    public void enterDeliveryLocation(String pincode) {
        wait.until(ExpectedConditions.visibilityOf(deliveryLocationInput)).clear();
        deliveryLocationInput.sendKeys(pincode);
    }
    public void checkDelivery() {
        wait.until(ExpectedConditions.elementToBeClickable(checkDeliveryBtn)).click();
    }
    public void enterDeliveryDate() {
        // Capture dynamic delivery date from page
        String date = wait.until(ExpectedConditions.visibilityOf(deliveryDateSpan)).getText();
        wait.until(ExpectedConditions.elementToBeClickable(enterDeliveryDateInput)).clear();
        enterDeliveryDateInput.sendKeys(date);
    }
    public void addToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
    }
 
    public void goToCartBtn() {
		 wait.until(ExpectedConditions.elementToBeClickable(goToCartBtn)).click();
	}

 
    public int getCartCount() {
        try {
            return Integer.parseInt(cartCount.getText().replaceAll("\\D+", ""));
        } catch (Exception e) {
            return 0;
        }
    }
    public void removeFromCart() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(removeFromCartBtn)).click();
            System.out.println(" Item removed from cart successfully ");
        } catch (Exception e) {
            System.out.println("Unable to remove item from cart: " + e.getMessage());
            throw e;
        }
    }
}