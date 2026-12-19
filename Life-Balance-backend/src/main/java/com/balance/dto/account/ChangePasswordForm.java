package com.balance.dto.account;


import jakarta.validation.constraints.NotBlank;


public record ChangePasswordForm(

        @NotBlank(
                message = "Please enter password."
        )
        String password

) {

}