package pages;

import net.serenitybdd.core.pages.WebElementFacade;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

public class HomePage extends PageObject {


    private WebDriver driver;
    @FindBy(xpath = "(//span[normalize-space()='Industries'])[2]")
    WebElementFacade industriesMenu;

    public void openHome() {
        openUrl("https://blankfactor.com");
    }

    @FindBy(xpath = "(//a[normalize-space()='Retirement and wealth'])[2]")
    WebElementFacade retirementAndWealth;

    public void clickIndustries() {
        waitFor(industriesMenu).waitUntilClickable();
        withAction()
                .moveToElement(industriesMenu)
                .pause(800)
                .perform();
        retirementAndWealth.waitUntilClickable();
        retirementAndWealth.click();
    }

    public void clickRetirement(){
       ;
    }


}
