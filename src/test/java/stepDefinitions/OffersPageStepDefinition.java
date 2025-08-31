package stepDefinitions;

import io.cucumber.java.en.Then;
import org.testng.Assert;
import pageObjects.LandingPage;
import pageObjects.OffersPage;
import utils.TestContextSetup;

public class OffersPageStepDefinition {
    public String offerPageProductName;
    public LandingPage landingPage;
    public OffersPage offersPage;
    TestContextSetup testContextSetup;

    public OffersPageStepDefinition(TestContextSetup testContextSetup){
        this.testContextSetup=testContextSetup;
        this.landingPage = testContextSetup.pageObjectManager.getLandingPage();
        this.offersPage = testContextSetup.pageObjectManager.getOffersPage();
    }

    @Then("^user searched for (.+) shortname in offers page$")
    public void user_searched_for_same_shortname_in_offers_page_to_check_if_product_exist(String shortName) throws InterruptedException {
        switchToOffersPage();
        offersPage.searchItem(shortName);
        Thread.sleep(2000);
        offerPageProductName = offersPage.getProductName();
    }
    public void switchToOffersPage(){
        landingPage.selectTopDealsPage();
        testContextSetup.genericUtils.SwitchWindowToChild();
    }
    @Then("validate product name in offers page matches with Landing Page")
    public void validate_product_name_in_offers_page() {
        Assert.assertEquals(offerPageProductName, testContextSetup.landingPageProductName);
    }


}
