package pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;
import net.thucydides.core.pages.PageObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;



import static org.junit.Assert.assertTrue;


public class LetsTalkPage extends PageObject {
    private static final Logger log = LoggerFactory.getLogger(LetsTalkPage.class);

    @FindBy(xpath = "(//*[contains(text(),'Let’s talk')])[1]")
    WebElementFacade pageTitleText;

    public void verifyUrl() {
        String currentUrl = getDriver().getCurrentUrl();
        log.info("URL: " + currentUrl);
        assertTrue("La URL no contiene 'content'", currentUrl.contains("contact"));
    }

    public void verifyPageTitle() {
        String pageTitle = getDriver().getTitle();
        log.info("Page title: " + pageTitle);
        assertTrue("Titulo", pageTitle.contains("Contact"));
    }

    public void printTitleText() {
        pageTitleText.waitUntilPresent();
        log.info("Visible title text: " + pageTitleText.getText());
    }


}
