package org.symphonyoss.fin.security.id;

import org.symphonyoss.TaxonomyElement;

public abstract class SecId extends TaxonomyElement {

	protected SecId() {
		super();
	}

	protected SecId(String value) {
		super(value);
	}

	@Override
	public String getSymbolPrefix() {
		return "$";
	}

	
}
