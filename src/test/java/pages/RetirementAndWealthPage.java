package pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;


public class RetirementAndWealthPage extends PageObject {

    @FindBy(xpath = "//*[contains(text(),'Powering innovation in')]")
    WebElementFacade title;
    @FindBy(xpath = "//div[@class='card-text' and contains(normalize-space(.),'AI')]")
    WebElementFacade aiMachineLearningTile;
    @FindBy(xpath = "//*[contains(text(),'Automate your operations and get to market quickly')]")
    WebElementFacade aiHoverText;
    @FindBy(xpath = "//*[@title=\"Let's get started\"]")
    WebElementFacade buttonLetGetStarted;


        private void forceScroll() {
            evaluateJavascript("window.scrollBy(0, 800);");
            waitFor(500);
            evaluateJavascript("window.scrollBy(0, 800);");
        }

        public String getAiMachineLearningText() {
            forceScroll();
            title.waitUntilPresent();
            aiMachineLearningTile.waitUntilPresent();

            withAction()
                    .moveToElement(aiMachineLearningTile)
                    .pause(500)
                    .perform();

            aiHoverText.waitUntilVisible();
            return aiHoverText.getText();
        }

        public void goToLetsGetStarted() {
            forceScroll();
            buttonLetGetStarted.waitUntilClickable().click();
        }

}
