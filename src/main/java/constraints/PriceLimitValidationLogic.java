package constraints;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.math.BigDecimal;

public class PriceLimitValidationLogic implements ConstraintValidator<PriceLimit, BigDecimal> {
    private BigDecimal upperLimit;

    @Override public void initialize( PriceLimit annotation )
    {
        this.upperLimit = new BigDecimal( String.valueOf( annotation.limit() ) );
    }

    @Override public boolean isValid( BigDecimal valueOfGamePriceField, ConstraintValidatorContext context )
    {
        if ( valueOfGamePriceField == null )
        {
            return true; // Consider null values as valid
        }

        return valueOfGamePriceField.compareTo( upperLimit ) < 0;
    }
}
