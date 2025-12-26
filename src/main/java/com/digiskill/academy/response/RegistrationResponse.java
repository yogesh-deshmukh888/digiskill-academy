package com.digiskill.academy.response;

public class RegistrationResponse {

    private String status;          // CONFIRMED / WAITLISTED / INFO
    private String message;
    private String registrationId;

    public RegistrationResponse() {}

    public static RegistrationResponse confirmed(String id) {
        RegistrationResponse res = new RegistrationResponse();
        res.status = "CONFIRMED";
        res.message = "Registration successful";
        res.registrationId = id;
        return res;
    }

    public static RegistrationResponse waitlisted() {
        RegistrationResponse res = new RegistrationResponse();
        res.status = "WAITLISTED";
        res.message = "Workshop is full. Added to waitlist.";
        return res;
    }

    public static RegistrationResponse info(String message) {
        RegistrationResponse res = new RegistrationResponse();
        res.status = "INFO";
        res.message = message;
        return res;
    }

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public String getRegistrationId() {
        return registrationId;
    }
}
