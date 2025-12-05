package tests;
 
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.ProductPage;
 
public class AddToCartTest extends BaseTest {
 
    @DataProvider(name = "searchData")
    public Object[][] getSearchData() {
        return new Object[][] {
                {"cat"},
               // {"dog"},
                //{"toys"}
        };
    }
 
    @Test(dataProvider = "searchData")
    public void searchAndAddProductToCart(String searchKeyword) throws InterruptedException {
        ProductPage productPage = new ProductPage(driver);
 
        // Search for product
        productPage.searchProduct(searchKeyword);
        Thread.sleep(2000);
 
        // Click first product
        productPage.clickFirstProduct();
        Thread.sleep(2000);
 
        // Select best offer
        productPage.selectBestOffer();
        Thread.sleep(1000);
 
        // Get cart count before adding
        int beforeCount = productPage.getCartCount();
 
        // Add product to cart
        productPage.addToCart();
        Thread.sleep(2000);
        
        // Go to cart
        productPage.goToCartBtn();
 
//        // Get cart count after adding
//        int afterCount = productPage.getCartCount();
//
//        // Verify cart incremented
//        Assert.assertTrue(afterCount > beforeCount, "Product was not added to cart");
 
      
    }
}