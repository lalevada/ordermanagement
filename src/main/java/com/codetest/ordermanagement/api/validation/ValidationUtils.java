package com.codetest.ordermanagement.api.validation;

import jakarta.validation.ConstraintValidatorContext;
import org.hibernate.validator.constraintvalidation.HibernateConstraintValidatorContext;

import java.util.Map;

public class ValidationUtils {

    public static void buildTemplateMessage(final Map<String, Object> params,
                                            final String template,
                                            final ConstraintValidatorContext context) {

        HibernateConstraintValidatorContext hibernateContext =
                context.unwrap(HibernateConstraintValidatorContext.class);

        hibernateContext.disableDefaultConstraintViolation();
        params.forEach((k, v) -> hibernateContext.addMessageParameter(k, v.toString()));
        hibernateContext.buildConstraintViolationWithTemplate(template)
                .addConstraintViolation();
    }
}
