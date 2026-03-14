package com.codetest.ordermanagement.api.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = ProductExistsValidator.class)
@Target( {ElementType.PARAMETER, ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface ProductExists {
    String message() default "Product does not exist.";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}