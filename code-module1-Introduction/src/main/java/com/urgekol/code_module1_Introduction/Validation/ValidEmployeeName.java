package com.urgekol.code_module1_Introduction.Validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented                                                     // Shows in Javadoc
@Constraint(validatedBy = ValidEmployeeNameValidator.class)     // Connects the validator
@Target(ElementType.FIELD)                                      // Can be used on fields
@Retention(RetentionPolicy.RUNTIME)                             // Available while the app runs
public @interface ValidEmployeeName
{

    String message() default "Employee name must be between {min} and {max} characters";

    Class<?>[] groups() default {};                     // Compulsory

    Class<? extends Payload>[] payload() default {};    // Compulsory

    int min() default 2;

    int max() default 50;
}