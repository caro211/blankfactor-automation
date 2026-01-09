package pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;
import net.thucydides.core.pages.PageObject;
import static org.junit.Assert.assertTrue;


public class LetsTalkPage extends PageObject {
    @FindBy(xpath = "(//*[contains(text(),'Let’s talk')])[1]")
    WebElementFacade pageTitleText;

    public void verifyUrl() {
        String currentUrl = getDriver().getCurrentUrl();
        System.out.println("URL: " + currentUrl);
        assertTrue("La URL no contiene 'content'", currentUrl.contains("contact"));
    }

    public void verifyPageTitle() {
        String pageTitle = getDriver().getTitle();
        System.out.println("Page title: " + pageTitle);
        assertTrue("Titulo", pageTitle.contains("Contact"));
    }

    public void printTitleText() {
        pageTitleText.waitUntilPresent();
        System.out.println("Visible title text: " + pageTitleText.getText());
    }


}
