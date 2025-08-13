package com.ims.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class ProductTests extends BaseTest {
    private WebDriverWait w() { return new WebDriverWait(driver, Duration.ofSeconds(10)); }

    @Test
    public void addProduct() {
        driver.get(baseUrl);
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("admin123");
        driver.findElement(By.id("loginBtn")).click();
        w().until(ExpectedConditions.visibilityOfElementLocated(By.id("addProduct")));
        driver.findElement(By.id("addProduct")).click();
        driver.findElement(By.id("name")).sendKeys("IMS Selenium Item");
        driver.findElement(By.id("sku")).sendKeys("IMS001");
        driver.findElement(By.id("price")).sendKeys("19.99");
        driver.findElement(By.id("qty")).sendKeys("12");
        driver.findElement(By.id("saveProduct")).click();
        WebElement row = w().until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//td[text()='IMS Selenium Item']")));
        Assert.assertTrue(row.isDisplayed());
    }

    @Test
    public void updateProduct() {
        driver.get(baseUrl);
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("admin123");
        driver.findElement(By.id("loginBtn")).click();
        w().until(ExpectedConditions.visibilityOfElementLocated(By.id("search")));
        WebElement search = driver.findElement(By.id("search"));
        search.sendKeys("IMS Selenium Item");
        search.sendKeys(Keys.ENTER);
        w().until(ExpectedConditions.elementToBeClickable(By.id("editProduct"))).click();
        WebElement price = driver.findElement(By.id("price"));
        price.clear();
        price.sendKeys("24.99");
        driver.findElement(By.id("saveProduct")).click();
        WebElement row = w().until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//td[text()='24.99']")));
        Assert.assertTrue(row.isDisplayed());
    }

    @Test
    public void deleteProduct() {
        driver.get(baseUrl);
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("admin123");
        driver.findElement(By.id("loginBtn")).click();
        w().until(ExpectedConditions.visibilityOfElementLocated(By.id("search")));
        WebElement search = driver.findElement(By.id("search"));
        search.sendKeys("IMS Selenium Item");
        search.sendKeys(Keys.ENTER);
        w().until(ExpectedConditions.elementToBeClickable(By.id("deleteProduct"))).click();
        w().until(ExpectedConditions.elementToBeClickable(By.id("confirmDelete"))).click();
        boolean present = driver.findElements(By.xpath("//td[text()='IMS Selenium Item']")).size() > 0;
        Assert.assertFalse(present);
    }

    @Test
    public void searchProduct() {
        driver.get(baseUrl);
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("admin123");
        driver.findElement(By.id("loginBtn")).click();
        w().until(ExpectedConditions.visibilityOfElementLocated(By.id("search")));
        WebElement search = driver.findElement(By.id("search"));
        search.sendKeys("Laptop");
        search.sendKeys(Keys.ENTER);
        WebElement table = w().until(ExpectedConditions.visibilityOfElementLocated(By.id("productTable")));
        Assert.assertTrue(table.isDisplayed());
    }
}
