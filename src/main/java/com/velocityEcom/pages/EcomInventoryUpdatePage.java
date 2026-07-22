package com.velocityEcom.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EcomInventoryUpdatePage {

    @FindBy(xpath = "//a[text()='Inventory Update']")
    private WebElement inventoryUpdateButton;

    @FindBy(xpath = "(//div[@class='stat-value'])[1]")
    private WebElement totalEntries;

    @FindBy(xpath = "(//div[@class='stat-value'])[2]")
    private WebElement open_Partial;

    @FindBy(xpath = "(//div[@class='stat-value'])[3]")
    private WebElement fullyReceived;

    @FindBy(xpath = "(//div[@class='stat-value'])[4]")
    private WebElement pendingReceiving;

    public EcomInventoryUpdatePage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void clickOnInventoryUpdateButton() {
        inventoryUpdateButton.click();
        System.out.println("clicking on inventoryUpdateButton");
    }

    public String getTotalEntries() {
        System.out.println("getting total entries");
        return totalEntries.getText();
    }

    public String getOpen_PartialOrders() {
        System.out.println("getting Open_PartialOrders ");
        return open_Partial.getText();
    }

    public String getfullyReceivedOrders() {
        System.out.println("getting fullyReceivedOrders ");
        return fullyReceived.getText();
    }

    public String getPendingReceivingOrders() {
        System.out.println("getting PendingReceivingOrders ");
        return pendingReceiving.getText();
    }
}
