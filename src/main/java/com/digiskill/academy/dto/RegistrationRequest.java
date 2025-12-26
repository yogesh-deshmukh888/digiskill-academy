package com.digiskill.academy.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class RegistrationRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;

    @NotNull(message = "Workshop ID is required")
    private Long workshopId;

    public RegistrationRequest() {}

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Long getWorkshopId() {
        return workshopId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setWorkshopId(Long workshopId) {
        this.workshopId = workshopId;
    }
}
