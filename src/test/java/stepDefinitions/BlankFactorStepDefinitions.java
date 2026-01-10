package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.HomePage;
import pages.LetsTalkPage;
import pages.RetirementAndWealthPage;

public class BlankFactorStepDefinitions {
    private static final Logger log = LoggerFactory.getLogger(BlankFactorStepDefinitions.class);
    @Steps
    HomePage homePage;
    RetirementAndWealthPage retirementPage;
    LetsTalkPage talkPage;



    @Given("I open the Blankfactor website")
    public void i_open_the_blankfactor_website() {
        homePage.openHome();
        homePage.clickIndustries();

    }
    @When("I navigate to the Retirement and Wealth section")
    public void i_navigate_to_the_retirement_and_wealth_section() {
        String text = retirementPage.getAiMachineLearningText();
        log.info("AI & ML text: " + text);
        retirementPage.goToLetsGetStarted();
    }
    @Then("I should see the contact page")
    public void i_should_see_the_contact_page() {
        talkPage.verifyUrl();
        talkPage.verifyPageTitle();
        talkPage.printTitleText();

    }

}
