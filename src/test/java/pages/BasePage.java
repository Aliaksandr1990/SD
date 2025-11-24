package pages;

import org.openqa.selenium.WebDriver;

public abstract class BasePage {

    WebDriver driver;
    protected final String BASE_URL = "https://www.saucedemo.com";

    public BasePage(WebDriver driver) {
        this.driver = driver;
        System.out.println("BasePage");
    }

    public abstract void open();
}
