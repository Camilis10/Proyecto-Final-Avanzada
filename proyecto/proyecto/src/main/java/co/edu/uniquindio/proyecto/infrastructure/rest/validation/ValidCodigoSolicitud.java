package co.edu.uniquindio.proyecto.infrastructure.rest.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = CodigoSolicitudValidator.class)
@Documented
public @interface ValidCodigoSolicitud {
    String message() default "Código de solicitud inválido (Ej: ABC-1234)";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}