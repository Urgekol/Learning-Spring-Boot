package com.urgekol.code_module1_Introduction.Validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ValidCustomerNameValidator
        implements ConstraintValidator<ValidCustomerName, String>
{

    private int min;
    private int max;

    @Override
    public void initialize(ValidCustomerName annotation)
    {
        min = annotation.min();
        max = annotation.max();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context)
    {

        if (value == null)
        {
            return false;
        }

        if (value.isBlank())
        {
            return false;
        }

        int length = value.trim().length();

        return length >= min && length <= max;
    }
}