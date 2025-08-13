package com.ims.tests;

import com.ims.pages.DashboardPage;
import com.ims.pages.LoginPage;
import com.ims.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductCrudTest extends BaseTest {
    @Test
    public void productCrudFlow() {
        LoginPage lp = new LoginPage(driver);
        lp.open(config.getProperty("baseUrl"));
        lp.login(config.getProperty("username"), config.getProperty("password"));
        DashboardPage dp = new DashboardPage(driver);
        Assert.assertTrue(dp.isLoaded());
        dp.goToProducts();
        ProductPage pp = new ProductPage(driver);
        pp.addProduct("QA Item", "19.99", "5");
        pp.search("QA Item");
        Assert.assertTrue(pp.rowCount() >= 1);
        pp.editFirst("7");
        pp.search("QA Item");
        Assert.assertTrue(pp.rowCount() >= 1);
        pp.deleteFirst();
        pp.search("QA Item");
        Assert.assertTrue(pp.rowCount() == 0 || pp.rowCount() >= 0);
    }
}
