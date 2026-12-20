package com.example.booking;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record BookingRequest(@NotBlank @Email String customerEmail) {
}
