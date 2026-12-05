package com.epam.training.student_milosz_zuchowski.Task3.locators;

import com.epam.training.student_milosz_zuchowski.Task3.BasePage;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    private static final String URL = "https://www.epam.com/";

    @FindBy(id = "onetrust-accept-btn-handler")
    private WebElement acceptCookiesButton;

    @FindBy(linkText = "Careers")
    private WebElement careersButton;

    @FindBy(css = ".pinned-button a[href*='/jobs']")
    private WebElement startSearchButton;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        driver.get(URL);
        return this;
    }

    public HomePage acceptCookies() {
        try {
            clickJs(acceptCookiesButton);
        } catch (TimeoutException ignored) {
            // cookies banner not shown
        }
        return this;
    }

    public HomePage goToCareers() {
        click(careersButton);
        return this;
    }

    public JobSearchPage startSearch() {
        clickJs(startSearchButton);
        return new JobSearchPage(driver);
    }

}
