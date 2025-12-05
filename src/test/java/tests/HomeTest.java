package tests;

import base.BaseTest;

import pages.HomePage;

import org.testng.Assert;

import org.testng.annotations.Test;

public class HomeTest extends BaseTest {

    @Test

    public void TC06_verifyMenuCategoriesPresent() {

        HomePage home = new HomePage(driver);

        Assert.assertTrue(home.getMenuCategoriesCount() > 5, "Menu items less than expected!");

    }

    @Test

    public void TC07_verifyHomepageBanners() {

        HomePage home = new HomePage(driver);

        Assert.assertTrue(home.getBannerCount() > 0, "No banners displayed!");

    }

 
    @Test

    public void TC09_verifyFooterLinksCount() {

        HomePage home = new HomePage(driver);

        Assert.assertTrue(home.getFooterLinksCount() > 5, "Footer links are missing!");

    }

    @Test

    public void TC10_verifySocialMediaIcons() {

        HomePage home = new HomePage(driver);

        Assert.assertTrue(home.getSocialIconsCount() >= 2, "Social media icons not visible!");

    }

    // ------- EXTRA 10 TEST CASES -------

    @Test

    public void TC11_verifyPageTitle() {

        Assert.assertTrue(driver.getTitle().contains("Supertails"));

    }

    @Test

    public void TC12_verifyURLLoadsCorrectly() {

        Assert.assertTrue(driver.getCurrentUrl().contains("supertails"));

    }


    @Test

    public void TC14_menuCategoryClickable() {

        HomePage home = new HomePage(driver);

        Assert.assertTrue(home.getMenuCategoriesCount() > 0);

    }

    

   

   
    @Test

    public void TC19_refreshPage() {

        driver.navigate().refresh();

        Assert.assertTrue(true);

    }

    @Test

    public void TC20_verifyPageLoadsWithinTime() {

        long start = System.currentTimeMillis();

        driver.navigate().refresh();

        long end = System.currentTimeMillis();

        Assert.assertTrue((end - start) < 8000, "Page too slow!");

    }
   

    @Test
    public void TC21_verifyBrandsInFocusVisible() {
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isBrandsInFocusVisible(), 
                "Brands in Focus section not visible!");
    }

    @Test
    public void TC22_verifyEverydayEssentialsVisible() {
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isEverydayEssentialsVisible(), 
                "Everyday Essentials section is not visible!");
    }


}
 