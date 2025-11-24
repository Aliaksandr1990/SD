package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage{

    private static final By TITLE = By.xpath("//span[@data-test='title' and text()='Products']");

    public InventoryPage(WebDriver driver) {
        super(driver);
        System.out.println("InventoryPage");
    }

    @Override
    public void open() {
        driver.get(BASE_URL +"/inventory.html");
    }


    public boolean pageIsOpen() {
       return driver.findElement(TITLE).isDisplayed();
    }
}
