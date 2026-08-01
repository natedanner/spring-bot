package org.finos.springbot.teams.handlers;

import com.microsoft.bot.schema.Attachment;
import org.finos.springbot.workflow.response.AttachmentResponse;

public interface AttachmentHandler {

	public Attachment formatAttachment(AttachmentResponse ar);
}
