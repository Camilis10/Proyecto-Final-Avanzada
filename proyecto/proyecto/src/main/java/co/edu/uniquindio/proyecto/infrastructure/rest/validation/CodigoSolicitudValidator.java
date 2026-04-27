package co.edu.uniquindio.proyecto.infrastructure.rest.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.regex.Pattern;

public class CodigoSolicitudValidator implements ConstraintValidator<ValidCodigoSolicitud, String> {

    private static final Pattern PATTERN = Pattern.compile("^[A-Z]{3}-\\d{1,4}$");

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) return true; // @NotNull se encarga de los nulos
        return PATTERN.matcher(value).matches();
    }
}