package com.urgekol.code_module1_Introduction.Validation;

import jakarta.validation.Constraint;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = ValidCustomerNameValidator.class)
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidCustomerName
{

    String message() default "Customer name must be between 2 and 50 characters";

    int min() default 2;

    int max() default 50;
}