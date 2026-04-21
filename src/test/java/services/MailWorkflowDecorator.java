package services;

import models.EmailMessage;

public abstract class MailWorkflowDecorator implements MailWorkflow {

    protected final MailWorkflow delegate;

    protected MailWorkflowDecorator(MailWorkflow delegate) {
        this.delegate = delegate;
    }

    @Override
    public void verifyDraftAndSentFlow(EmailMessage emailMessage) {
        delegate.verifyDraftAndSentFlow(emailMessage);
    }
}
