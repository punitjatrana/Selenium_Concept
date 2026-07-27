package Tests;

import org.testng.annotations.Test;

import Base.BaseClass;
import pages.SearchPage;

public class SearchTest extends BaseClass {

    SearchPage search;

    @Test(dependsOnMethods = "Tests.LoginTest.loginTest")
   // @Test(priority = 2)
    
    public void searchTest() {
        search = new SearchPage(getDriver());

        search.searchBox(prop.getProperty("product"));
        search.searchProduct();
        search.selectCapacity();
        search.selectProduct();
        search.fetchRam();
    }
}
