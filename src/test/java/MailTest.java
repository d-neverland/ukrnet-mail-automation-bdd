import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ComposePage;
import pages.InboxPage;
import pages.LoginPage;

public class MailTest extends BaseTest {

    private static final String EMAIL = "dummybox@ukr.net";
    private static final String PASSWORD = "@JavaTestNG123";
    private static final String RECIPIENT = "darianeverland@gmail.com";
    private static final String SUBJECT_PREFIX = "Test Subject ";
    private static final String BODY = "Test Body";

    @Test
    public void mailFlowTest() {

        LoginPage loginPage = new LoginPage(driver);
        InboxPage inboxPage = new InboxPage(driver);
        ComposePage composePage = new ComposePage(driver);

        String subject = SUBJECT_PREFIX + System.currentTimeMillis();

        loginPage.login(EMAIL, PASSWORD);
        Assert.assertTrue(inboxPage.isLoginSuccessful(), "Login failed");

        inboxPage.clickCompose();
        composePage.fillEmail(RECIPIENT, subject, BODY);

        inboxPage.openDrafts();
        Assert.assertTrue(inboxPage.isDraftPresent(subject), "Draft is not present in Drafts folder");

        inboxPage.openDraftBySubject(subject);

        composePage.sendEmail();

        inboxPage.openDrafts();
        Assert.assertTrue(inboxPage.isDraftAbsent(subject), "Draft is still present in Drafts folder after sending");

        inboxPage.openSent();
        Assert.assertTrue(inboxPage.isSentPresent(subject), "Email is not present in Sent folder");
    }
}
