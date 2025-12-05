package tests;

import base.BaseTest;
import org.testng.annotations.*;
import pages.FilterPage;
import pages.ProductPage;
import utilities.ExcelUtil;

public class FilterTest extends BaseTest {

    @DataProvider(name = "filterData")
    public Object[][] getData() {
        return ExcelUtil.getExcelData("src/test/resources/FiltersData.xlsx", "Filters");
    }

    @Test(dataProvider = "filterData")
    public void applyFiltersTest(String search, String pet, String pType,
                                 String category, String bSize, String brand)
            throws Exception {

        ProductPage productPage = new ProductPage(driver);
        FilterPage filterPage = new FilterPage(driver);

        productPage.searchProduct(search);
        Thread.sleep(2000);

        filterPage.applyFilters(pet, pType, category, bSize, brand);

        productPage.clickFirstProduct();
        Thread.sleep(2000);

        productPage.selectBestOffer();
        productPage.addToCart();
        Thread.sleep(1500);

        productPage.goToCartBtn();
        productPage.removeFromCart();
    }
}
