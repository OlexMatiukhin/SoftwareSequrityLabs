package edu3431.matiukhin.softwaresecurity1.auth;/*
@author sasha
@project SoftwareSecurity1
@class AuthenificationRequest
@version 1.0.0
@since 08.12.2025 - 02 - 30
*/

import lombok.NonNull;

public class AuthenticationRequest {
    @NonNull
    private String login;
    @NonNull
    private String password;

}
