package com.balance.dto.anonymous.input;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public record SignUpForm(

        @NotBlank(
                message = "Please enter your name."
        )
        String name,


        @Email(
                message = "Please enter valid email."
        )
        @NotBlank(
                message = "Please enter email for login."
        )
        String email,


        @NotBlank(
                message = "Please enter password."
        )
        @Size(
                min = 8,
                message = "Password must be at least 8 characters."
        )
        String password

) {

}