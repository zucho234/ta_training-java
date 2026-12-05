package com.epam.training.student_milosz_zuchowski.Task3.filedownload;

import com.epam.training.student_milosz_zuchowski.Task3.BasePage;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class EpamHomePage extends BasePage {

    private static final String URL = "https://www.epam.com/";

    @FindBy(id = "onetrust-accept-btn-handler")
    private WebElement acceptCookiesButton;

    @FindBy(tagName = "footer")
    private WebElement footer;

    @FindBy(css = "a[href*='Code_of_Ethical_Conduct.pdf']")
    private WebElement EthicalConductPdfButton;

    public EpamHomePage(WebDriver driver) {
        super(driver);
    }

    public EpamHomePage open() {
        driver.get(URL);
        return this;
    }

    public EpamHomePage acceptCookies() {
        try {
            clickJs(acceptCookiesButton);
        } catch (TimeoutException ignored) {
            // cookies banner not shown
        }
        return this;
    }

    public EpamHomePage scrollToFooter() {
        Actions actions = new Actions(driver);
        for (int i = 0; i < 20; i++) {
            actions.scrollByAmount(0,800).perform();
            if(footer.isDisplayed()){
                actions.scrollToElement(footer).perform();
                break;
            }
        }
        return this;
    }

    public void downloadEthicalConductPdf() {
        clickJs(EthicalConductPdfButton);
    }
}
