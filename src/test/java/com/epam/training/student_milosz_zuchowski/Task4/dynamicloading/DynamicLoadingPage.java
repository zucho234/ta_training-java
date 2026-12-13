package com.epam.training.student_milosz_zuchowski.Task4.dynamicloading;

import com.epam.training.student_milosz_zuchowski.Task4.BasePage;
import com.epam.training.student_milosz_zuchowski.Task4.config.ConfigurationManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DynamicLoadingPage extends BasePage {

    @FindBy(css = "#start button")
    private WebElement startButton;

    @FindBy(id = "loading")
    private WebElement loadingIndicator;

    @FindBy(css = "#finish h4")
    private WebElement finishMessage;

    public DynamicLoadingPage(WebDriver driver) {
        super(driver);
    }

    public DynamicLoadingPage open() {
        driver.get(ConfigurationManager.getInstance().getDynamicLoadingUrl());
        return this;
    }

    public DynamicLoadingPage clickStartButton() {
        click(startButton);
        return this;
    }

    public DynamicLoadingPage waitUntilLoaded() {
        wait.until(ExpectedConditions.invisibilityOf(loadingIndicator));
        wait.until(ExpectedConditions.visibilityOf(finishMessage));
        return this;
    }

    public String getFinishText() {
        return textOf(finishMessage);
    }

}
