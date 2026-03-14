package com.codetest.ordermanagement.api.validation;

import com.codetest.ordermanagement.core.service.ProductService;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class ProductExistsValidator implements ConstraintValidator<ProductExists, Long> {

    private final String clientExistsTemplate = "Product does not exist,  id =  {id}.";

    private final ProductService productService;

    public ProductExistsValidator(ProductService productService) {
        this.productService = productService;
    }

    @Override
    public boolean isValid(Long productId, ConstraintValidatorContext constraintValidatorContext) {
        if (productId == null) {
            return true;
        }

        boolean isValid = true;
        if (productService.getProductById(productId).isEmpty()) {
            Map<String, Object> params = Map.of("id", productId);
            ValidationUtils.buildTemplateMessage(params, clientExistsTemplate, constraintValidatorContext);
            isValid = false;
        }
        return isValid;
    }

    @Override
    public void initialize(ProductExists constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }
}
