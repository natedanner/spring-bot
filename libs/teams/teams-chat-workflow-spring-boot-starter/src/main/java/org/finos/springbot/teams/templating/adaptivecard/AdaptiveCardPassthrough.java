package org.finos.springbot.teams.templating.adaptivecard;

import com.fasterxml.jackson.databind.JsonNode;
import org.finos.springbot.workflow.response.WorkResponse;

public class AdaptiveCardPassthrough {

	private static final String ADAPTIVE_CARD = "AdaptiveCard";
	private static final String ADAPTIVE_CARD_TYPE = "type";

	private final JsonNode jsonNode;

	public AdaptiveCardPassthrough(JsonNode jsonNode) {
		this.jsonNode = jsonNode;
	}

	public JsonNode getJsonNode() {
		return jsonNode;
	}

	public static boolean isAdaptiveCard(WorkResponse wr) {
		if (wr.getFormObject() instanceof AdaptiveCardPassthrough) {
			AdaptiveCardPassthrough passthrough = (AdaptiveCardPassthrough) wr.getFormObject();
			JsonNode node = passthrough.getJsonNode();
			JsonNode adaptiveNode = node.get(ADAPTIVE_CARD_TYPE);
			return ADAPTIVE_CARD.equals(adaptiveNode.asText());
		}
		
		return false;
	}

}
