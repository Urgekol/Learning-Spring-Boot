package com.urgekol.code_module1_Introduction.DTO;

import com.urgekol.code_module1_Introduction.Validation.ValidEmployeeName;
import jakarta.validation.constraints.*;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO                                    // Used for requests and responses
{
    private Integer id;                                     // Database creates it

    @NotBlank(message = "Name cannot be blank")
    @ValidEmployeeName                                      // Our custom annotation
    private String name;

    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Invalid email format")
    private String email;

    @NotNull(message = "Age is required")
    @Min(value = 18, message = "Employee must be at least 18 years old")
    @Max(value = 65, message = "Employee age cannot exceed 65")
    private Integer age;
}