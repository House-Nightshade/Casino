package com.nightshade.casino.banking.controller.user.requests;

import jakarta.validation.constraints.NotBlank;

public record CreateUserRequest(@NotBlank String firstName, @NotBlank String lastName) {
}
