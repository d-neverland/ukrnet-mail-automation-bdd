package tests;

import config.TestConfig;
import models.EmailMessage;
import models.UserCredentials;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.PageObjectFactory;
import services.DefaultMailWorkflow;
import services.LoggingMailWorkflowDecorator;
import services.MailWorkflow;
import utils.MailTestData;

public class MailWorkflowTest extends BaseTest {

    private static final TestConfig CONFIG = TestConfig.getInstance();
    private final UserCredentials userCredentials = CONFIG.getUserCredentials();
    private final String recipient = CONFIG.getDefaultRecipient();

    @BeforeMethod(alwaysRun = true)
    public void testSetUp(ITestContext context) {
        super.setUp(context);
    }

    @AfterMethod(alwaysRun = true)
    public void testTearDown() {
        super.tearDown();
    }

    @Test(groups = {"smoke", "regression"})
    public void mailFlowTest() {
        EmailMessage emailMessage = MailTestData.buildMessage(
                recipient,
                "Plain text ",
                "Simple body text"
        );

        verifyDraftAndSentFlow(emailMessage);
    }

    @Test(groups = {"regression"})
    public void sendMailWithLongBodyDraft() {
        EmailMessage emailMessage = MailTestData.buildMessage(
                recipient,
                "Long body ",
                "This is a longer body text for verification of draft save and send flow."
        );

        verifyDraftAndSentFlow(emailMessage);
    }

    @Test(groups = {"regression"})
    public void sendMailWithSpecialCharactersDraft() {
        EmailMessage emailMessage = MailTestData.buildMessage(
                recipient,
                "Special chars !@#$% ",
                "Body with digits 123 and symbols !@#"
        );

        verifyDraftAndSentFlow(emailMessage);
    }

    private void verifyDraftAndSentFlow(EmailMessage emailMessage) {
        createMailWorkflow().verifyDraftAndSentFlow(emailMessage);
    }

    private MailWorkflow createMailWorkflow() {
        PageObjectFactory pageObjectFactory = new PageObjectFactory(driver);
        MailWorkflow workflow = new DefaultMailWorkflow(pageObjectFactory, userCredentials);
        return new LoggingMailWorkflowDecorator(workflow);
    }
}
