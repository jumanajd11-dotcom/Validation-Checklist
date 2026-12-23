package com.example.lab6.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {

    //Id:
    @NotNull(message = "Id should be not empty")
    @Min(value = 100, message = "Id length must be more than 2")
    private Integer id;

    //Name:
    @NotBlank(message = "Name should be not empty")
    @Size(min = 5, message = "Name length must be more than 4")
    @Pattern(regexp = "^[\\p{L} ]+$", message = "Name must contain only characters")
    private String name;

    //Email:
    @Email(message = "Email must be valid, Ex: name@gmail.com")
    private String email;

    //PhoneNumber:
    @Pattern(regexp = "^05[0-9]{8}$", message = "Phone number must start with 05 and be exactly 10 digits")
    private String phoneNumber;

    //Age:
    @NotNull(message = "Age should be not empty")
    @Min(value = 26, message = "Age must be more than 25")
    private Integer age;

    //Position:
    @NotEmpty(message = "Position should be not empty")
    @Pattern(regexp = "^(supervisor|coordinator)$", message = "Position must be supervisor or coordinator only")
    private String position;

    //onLeave:
    @AssertFalse(message = "onLeave must be initially false")
    private boolean onLeave;

    //hireDate:
    @NotNull(message = "Hire Date should be not empty")
    @PastOrPresent(message = "Hire Date must be in the present or the past")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime hireDate;

    //annualLeave:
    @NotNull(message = "Annual Leave should be not empty")
    @Positive(message = "Annual Leave must be positive number")
    private Integer annualLeave;
}
