package com.epam.training.student_milosz_zuchowski.Task4.carouselarticle;

import com.epam.training.student_milosz_zuchowski.Task4.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class InsightsPage extends BasePage {

    @FindBy(css = ".slider-ui-23 .slider__right-arrow")
    private WebElement nextSlideButton;

    @FindBy(css = ".slider-ui-23 .owl-item.active .single-slide__content-container")
    private WebElement activeSlideTitle;

    @FindBy(css = ".slider-ui-23 .owl-item.active a.slider-cta-link")
    private WebElement readMoreLink;

    public InsightsPage(WebDriver driver) {
        super(driver);
    }

    public InsightsPage moveCarouselTimes(int times) {
        scrollIntoView(nextSlideButton);
        for (int i = 0; i < times; i++) {
            String before = getActiveTitle();
            new Actions(driver)
                    .moveToElement(wait.until(ExpectedConditions.elementToBeClickable(nextSlideButton)))
                    .click()
                    .perform();
            wait.until(d -> !before.equals(activeSlideTitle.getText().trim().replaceAll("\\s+", " ")));
        }
        return this;
    }

    public String getActiveTitle() {
        return textOf(activeSlideTitle).trim().replaceAll("\\s+", " ");
    }

    public ArticlePage openReadMore() {
        WebElement cta = wait.until(ExpectedConditions.visibilityOf(readMoreLink));
        String href = cta.getAttribute("href");
        log.info("Open article href={}", href);
        if (href == null || href.trim().isEmpty()) {
            throw new IllegalStateException("Read more has no href");
        }
        driver.get(href);
        return new ArticlePage(driver);
    }
}