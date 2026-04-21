package services;

import models.EmailMessage;
import models.UserCredentials;
import org.testng.Assert;
import pages.ComposePage;
import pages.InboxPage;
import pages.LoginPage;
import pages.PageObjectFactory;

public class DefaultMailWorkflow implements MailWorkflow {

    private final PageObjectFactory pageObjectFactory;
    private final UserCredentials userCredentials;

    public DefaultMailWorkflow(PageObjectFactory pageObjectFactory, UserCredentials userCredentials) {
        this.pageObjectFactory = pageObjectFactory;
        this.userCredentials = userCredentials;
    }

    @Override
    public void verifyDraftAndSentFlow(EmailMessage emailMessage) {
        LoginPage loginPage = pageObjectFactory.loginPage();
        InboxPage inboxPage = pageObjectFactory.inboxPage();
        ComposePage composePage = pageObjectFactory.composePage();

        loginPage.login(userCredentials);
        Assert.assertTrue(inboxPage.isLoginSuccessful(), "Login failed");

        inboxPage.clickCompose();
        composePage.fillEmail(emailMessage);

        inboxPage.openDrafts();
        Assert.assertTrue(
                inboxPage.isDraftPresent(emailMessage.subject()),
                "Draft is not present in Drafts folder"
        );

        inboxPage.openDraftBySubject(emailMessage.subject());
        composePage.sendEmail();

        inboxPage.openDrafts();
        Assert.assertTrue(
                inboxPage.isDraftAbsent(emailMessage.subject()),
                "Draft is still present in Drafts folder after sending"
        );

        inboxPage.openSent();
        Assert.assertTrue(
                inboxPage.isSentPresent(emailMessage.subject()),
                "Email is not present in Sent folder"
        );
    }
}
