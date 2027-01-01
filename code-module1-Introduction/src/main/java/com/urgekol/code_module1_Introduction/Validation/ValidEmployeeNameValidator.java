package com.urgekol.code_module1_Introduction.Validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ValidEmployeeNameValidator
        implements ConstraintValidator<ValidEmployeeName, String>
{

    private int min;
    private int max;

    @Override
    public void initialize(ValidEmployeeName annotation)    // Reads min and max
    {
        min = annotation.min();
        max = annotation.max();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context)
    {

        if (value == null)
        {
            return true;                                // @NotBlank checks this
        }

        int length = value.trim().length();             // Blank name gives 0

        return length >= min && length <= max;
    }
}