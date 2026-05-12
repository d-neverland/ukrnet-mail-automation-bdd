package steps;

import config.TestConfig;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import models.EmailMessage;
import models.UserCredentials;
import org.testng.Assert;
import pages.ComposePage;
import pages.InboxPage;
import pages.LoginPage;
import pages.PageObjectFactory;
import utils.DriverHolder;
import utils.MailTestData;

public class MailWorkflowSteps {

    private static final TestConfig CONFIG = TestConfig.getInstance();
    private final UserCredentials userCredentials = CONFIG.getUserCredentials();

    private PageObjectFactory pageObjectFactory;
    private InboxPage inboxPage;
    private ComposePage composePage;
    private EmailMessage emailMessage;

    @Given("^the mail application is opened$")
    public void mailApplicationIsOpened() {
        pageObjectFactory = new PageObjectFactory(DriverHolder.getDriver());
        inboxPage = pageObjectFactory.inboxPage();
        composePage = pageObjectFactory.composePage();
    }

    @And("^the user is logged in$")
    public void userIsLoggedIn() {
        LoginPage loginPage = pageObjectFactory.loginPage();
        loginPage.login(userCredentials);
        Assert.assertTrue(inboxPage.isLoginSuccessful(), "Login failed");
    }

    @When("^the user creates an email to (default recipient|[^\\\"]+) with subject \"([^\"]+)\" and body \"([^\"]+)\"$")
    public void userCreatesEmail(String recipientAlias, String subject, String body) {
        String recipient = resolveRecipient(recipientAlias);
        emailMessage = MailTestData.buildMessage(recipient, subject, body);

        inboxPage.clickCompose();
        composePage.fillEmail(emailMessage);
    }

    @Then("^the email draft should be visible$")
    public void emailDraftShouldBeVisible() {
        inboxPage.openDrafts();
        Assert.assertTrue(
                inboxPage.isDraftPresent(emailMessage.subject()),
                "Draft is not present in Drafts folder"
        );
    }

    @When("^the user sends the draft email$")
    public void userSendsDraftEmail() {
        inboxPage.openDraftBySubject(emailMessage.subject());
        composePage.sendEmail();
    }

    @Then("^the draft should disappear$")
    public void draftShouldDisappear() {
        inboxPage.openDrafts();
        Assert.assertTrue(
                inboxPage.isDraftAbsent(emailMessage.subject()),
                "Draft is still present in Drafts folder after sending"
        );
    }

    @And("^the sent email should be visible$")
    public void sentEmailShouldBeVisible() {
        inboxPage.openSent();
        Assert.assertTrue(
                inboxPage.isSentPresent(emailMessage.subject()),
                "Email is not present in Sent folder"
        );
    }

    private String resolveRecipient(String recipientAlias) {
        if ("default recipient".equalsIgnoreCase(recipientAlias)) {
            return CONFIG.getDefaultRecipient();
        }
        return recipientAlias;
    }
}
