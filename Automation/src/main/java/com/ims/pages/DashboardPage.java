package com.ims.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {
    private WebDriver driver;
    private By dashboard = By.id("dashboard");
    private By productsNav = By.id("nav-products");
    public DashboardPage(WebDriver driver){ this.driver = driver; }
    public boolean isLoaded(){ return driver.findElement(dashboard).isDisplayed(); }
    public void goToProducts(){ driver.findElement(productsNav).click(); }
}
