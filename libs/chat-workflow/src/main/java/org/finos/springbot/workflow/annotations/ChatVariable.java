
package org.finos.springbot.workflow.annotations;

import java.lang.annotation.*;

import org.springframework.core.annotation.AliasFor;

@Target(ElementType.PARAMETER)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface ChatVariable {

	/**
	 * Alias for {@link #name}.
	 */
	@AliasFor("name")
	String value() default "";

	/**
	 * The name of the path variable to bind to.
	 */
	@AliasFor("value")
	String name() default "";

	/**
	 * Whether the chat variable is required.
	 */
	boolean required() default true;

}
