package com.epam.training.student_milosz_zuchowski.Task3.locators;

import com.epam.training.student_milosz_zuchowski.Task3.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class JobPage extends BasePage {

    @FindBy(tagName = "h1")
    private WebElement jobTitle;

    public JobPage(WebDriver driver) {
        super(driver);
    }

    public String getHeadingText() {
        return textOf(jobTitle);
    }

    public String getPageText() {
        return driver.getPageSource();
    }
}
