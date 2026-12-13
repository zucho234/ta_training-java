package com.epam.training.student_milosz_zuchowski.Task4.locators;

import com.epam.training.student_milosz_zuchowski.Task4.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class JobSearchPage extends BasePage {

    @FindBy(name = "search")
    private WebElement keywordInput;

    @FindBy(xpath = "//input[@name='search']/ancestor::form//button[@type='submit']")
    private WebElement searchButton;

    @FindBy(xpath = "(//a[contains(@href,'/vacancy/')])[1]")
    private WebElement firstVacancyLink;

    public JobSearchPage(WebDriver driver) {
        super(driver);
    }

    public JobSearchPage typeKeyword(String keyword) {
        type(keywordInput, keyword);
        return this;
    }

    public JobSearchPage submitSearch() {
        clickJs(searchButton);
        return this;
    }

    public JobPage openFirstJob() {
        clickJs(firstVacancyLink);
        return new JobPage(driver);
    }
}

