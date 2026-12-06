package com.epam.training.student_milosz_zuchowski.Task3.carouselarticle;

import com.epam.training.student_milosz_zuchowski.Task3.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ArticlePage extends BasePage {

    @FindBy(tagName = "h1")
    private WebElement heading;

    public ArticlePage(WebDriver driver) {
        super(driver);
    }

    public String getHeadingText() {
        return textOf(heading).trim().replaceAll("\\s+", " ");
    }
}
