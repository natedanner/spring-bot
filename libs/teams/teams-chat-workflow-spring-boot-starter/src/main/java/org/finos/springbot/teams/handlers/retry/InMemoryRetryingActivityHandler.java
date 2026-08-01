package org.finos.springbot.teams.handlers.retry;

import java.util.concurrent.*;
import java.util.function.Function;

import com.microsoft.bot.schema.Activity;
import com.microsoft.bot.schema.ResourceResponse;
import org.finos.springbot.teams.content.TeamsAddressable;
import org.finos.springbot.teams.conversations.TeamsConversations;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class InMemoryRetryingActivityHandler extends AbstractRetryingActivityHandler {

	protected static final Logger LOG = LoggerFactory.getLogger(InMemoryRetryingActivityHandler.class);
	
	static final ScheduledExecutorService SCHEDULER = new ScheduledThreadPoolExecutor(10);

	public InMemoryRetryingActivityHandler(TeamsConversations tc) {
		super(tc);
	}

	@Override
	public CompletableFuture<ResourceResponse> handleActivity(Activity activity, TeamsAddressable to) {
		CompletableFuture<ResourceResponse> f = tc.handleActivity(activity, to);
		for (int i = 0; i < teamsRetryCount; i++) {
			f = f.thenApply(CompletableFuture::completedFuture).exceptionally(t -> {
				if (isTooManyRequest(t)) {
					int ra = getRetryAfter((CompletionException) t);
					
					LOG.info("message inserted into InMemory Retry after {} with address id {}",ra, to.getKey());
					
					Executor afterRetryTime = createDelayedExecutor(ra, TimeUnit.SECONDS);
					return CompletableFuture.supplyAsync(() -> null, afterRetryTime)
							.thenCompose(m -> tc.handleActivity(activity, to));
				} else {
					return failed(t);
				}

			}).thenCompose(Function.identity());
		}
		return f;
	}


	private Executor createDelayedExecutor(long delay, TimeUnit unit) {
		return r -> SCHEDULER.schedule(r, delay, unit);
	}

}
