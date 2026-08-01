package org.finos.springbot.teams.content.serialization;

import java.util.List;

import com.microsoft.bot.schema.Entity;
import org.finos.springbot.teams.content.TeamsAddressable;

public class ParseContext {

	public TeamsAddressable within;
	public List<Entity> entities;
	
	public ParseContext(TeamsAddressable within, List<Entity> entities) {
		this.within = within;
		this.entities = entities;
	}

}
