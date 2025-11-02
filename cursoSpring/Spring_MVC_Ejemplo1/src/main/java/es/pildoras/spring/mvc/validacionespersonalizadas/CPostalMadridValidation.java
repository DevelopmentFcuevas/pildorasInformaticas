package es.pildoras.spring.mvc.validacionespersonalizadas;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class CPostalMadridValidation implements ConstraintValidator<CPostalMadrid, String> {
	
	private String prefijoCodigoMadrid;
	
	@Override
	public void initialize(CPostalMadrid elCodigo) {
		prefijoCodigoMadrid = elCodigo.value();
	}
	
	@Override
	public boolean isValid(String value, ConstraintValidatorContext context) {
		boolean valCodigo;
		
		if (value != null) {
			valCodigo = value.startsWith(prefijoCodigoMadrid);
		} else {
			return valCodigo = true;
		}
		
		return valCodigo;
	}

}
