package es.pildoras.spring.mvc.validacionespersonalizadas;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import javax.validation.Constraint;
import javax.validation.Payload;

@Constraint(validatedBy = CPostalMadrid.class)
@Target({ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface CPostalMadrid {

	public String value() default "28";
	
	public String  message() default "El codigo postal debe comenzar por 28";
	
	Class<?>[] groups() default {};
	
	Class<? extends Payload>[] payload() default {};
}
