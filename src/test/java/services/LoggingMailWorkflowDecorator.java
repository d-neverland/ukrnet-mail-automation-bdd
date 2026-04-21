package services;

import models.EmailMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoggingMailWorkflowDecorator extends MailWorkflowDecorator {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingMailWorkflowDecorator.class);

    public LoggingMailWorkflowDecorator(MailWorkflow delegate) {
        super(delegate);
    }

    @Override
    public void verifyDraftAndSentFlow(EmailMessage emailMessage) {
        LOGGER.info("[ACTION] Start mail workflow for subject '{}'", emailMessage.subject());
        delegate.verifyDraftAndSentFlow(emailMessage);
        LOGGER.info("[ACTION] Finish mail workflow for subject '{}'", emailMessage.subject());
    }
}
