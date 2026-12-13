package com.epam.training.student_milosz_zuchowski.Task4.carouselarticle;

import com.epam.training.student_milosz_zuchowski.Task4.BasePage;
import com.epam.training.student_milosz_zuchowski.Task4.config.ConfigurationManager;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class InsightsHomePage extends BasePage {

    @FindBy(id = "onetrust-accept-btn-handler")
    private WebElement acceptCookiesButton;

    @FindBy(linkText = "Insights")
    private WebElement insightsButton;

    public InsightsHomePage(WebDriver driver) {
        super(driver);
    }

    public InsightsHomePage open() {
        driver.get(ConfigurationManager.getInstance().getEpamUrl());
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

