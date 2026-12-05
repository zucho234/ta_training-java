package com.epam.training.student_milosz_zuchowski.Task3.carouselarticle;

import com.epam.training.student_milosz_zuchowski.Task3.BasePage;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class InsightsHomePage extends BasePage {

    private static final String URL = "https://www.epam.com/";

    @FindBy(id = "onetrust-accept-btn-handler")
    private WebElement acceptCookiesButton;

    @FindBy(linkText = "Insights")
    private WebElement insightsButton;

    public InsightsHomePage(WebDriver driver) {
        super(driver);
    }

    public InsightsHomePage open() {
        driver.get(URL);
        return this;
    }

    public InsightsHomePage acceptCookies() {
        try {
            clickJs(acceptCookiesButton);
        } catch (TimeoutException ignored) {
            // cookies banner not shown
        }
        return this;
    }

    public InsightsPage clickInsights() {
        click(insightsButton);
        return new InsightsPage(driver);
    }

}
