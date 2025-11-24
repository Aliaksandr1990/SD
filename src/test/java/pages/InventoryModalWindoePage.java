package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryModalWindoePage extends BasePage{

    public InventoryModalWindoePage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void open() {
        driver.get(BASE_URL +"dgdg");
        driver.findElement(By.xpath("")).click();
    }
}
