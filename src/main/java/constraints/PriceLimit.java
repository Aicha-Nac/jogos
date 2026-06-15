package constraints;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Documented
@Target( { FIELD } )
@Retention( RUNTIME )
@Constraint( validatedBy = { PriceLimitValidationLogic.class} )
public @interface PriceLimit {

    String message() default "{com.example.books.constraints.priceLimit}";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    double limit() default 500D;
}