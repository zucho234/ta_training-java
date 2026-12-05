package com.epam.training.student_milosz_zuchowski.Task3.dynamicloading;

import com.epam.training.student_milosz_zuchowski.Task3.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DynamicLoadingPage extends BasePage {

    private static final String URL = "https://the-internet.herokuapp.com/dynamic_loading/1";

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
        driver.get(URL);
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
