package com.ims.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class ProductPage {
    private WebDriver driver;
    private By addBtn = By.id("add-product");
    private By nameField = By.id("product-name");
    private By priceField = By.id("product-price");
    private By qtyField = By.id("product-qty");
    private By saveBtn = By.id("save-product");
    private By searchField = By.id("search");
    private By searchBtn = By.id("search-btn");
    private By tableRows = By.cssSelector("table tbody tr");
    private By editBtn = By.cssSelector("button.edit");
    private By deleteBtn = By.cssSelector("button.delete");
    private By confirmDelete = By.id("confirm-delete");
    public ProductPage(WebDriver driver){ this.driver = driver; }
    public void addProduct(String name, String price, String qty){
        driver.findElement(addBtn).click();
        driver.findElement(nameField).clear();
        driver.findElement(nameField).sendKeys(name);
        driver.findElement(priceField).clear();
        driver.findElement(priceField).sendKeys(price);
        driver.findElement(qtyField).clear();
        driver.findElement(qtyField).sendKeys(qty);
        driver.findElement(saveBtn).click();
    }
    public void search(String q){
        driver.findElement(searchField).clear();
        driver.findElement(searchField).sendKeys(q);
        driver.findElement(searchBtn).click();
    }
    public int rowCount(){
        List<WebElement> rows = driver.findElements(tableRows);
        return rows.size();
    }
    public void editFirst(String newQty){
        driver.findElements(editBtn).get(0).click();
        driver.findElement(qtyField).clear();
        driver.findElement(qtyField).sendKeys(newQty);
        driver.findElement(saveBtn).click();
    }
    public void deleteFirst(){
        driver.findElements(deleteBtn).get(0).click();
        driver.findElement(confirmDelete).click();
    }
}
