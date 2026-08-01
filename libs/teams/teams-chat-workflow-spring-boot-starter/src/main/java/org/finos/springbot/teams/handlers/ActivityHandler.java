package org.finos.springbot.teams.handlers;

import java.util.concurrent.CompletableFuture;

import com.microsoft.bot.schema.Activity;
import com.microsoft.bot.schema.ResourceResponse;
import org.finos.springbot.teams.content.TeamsAddressable;

public interface ActivityHandler {

	public CompletableFuture<ResourceResponse> handleActivity(Activity activity, TeamsAddressable to);
}
