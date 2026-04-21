package services;

import models.EmailMessage;

public interface MailWorkflow {

    void verifyDraftAndSentFlow(EmailMessage emailMessage);
}
