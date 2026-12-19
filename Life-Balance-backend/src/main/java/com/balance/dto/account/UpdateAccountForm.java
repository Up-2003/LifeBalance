package com.balance.dto.account;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;


public record UpdateAccountForm(

        @NotBlank(
                message = "Please enter name."
        )
        String name,


        @Email(
                message = "Please enter valid email."
        )
        @NotBlank(
                message = "Please enter email."
        )
        String email

) {

}