package com.mindarena.mindarena_backend.service;


import com.mindarena.mindarena_backend.dto.request.AuthenticationRequest;
import com.mindarena.mindarena_backend.dto.request.IntrospectRequest;
import com.mindarena.mindarena_backend.dto.request.LogoutRequest;
import com.mindarena.mindarena_backend.dto.request.RefreshRequest;
import com.mindarena.mindarena_backend.dto.response.AuthenticationResponse;
import com.mindarena.mindarena_backend.dto.response.IntrospectResponse;
import com.nimbusds.jose.JOSEException;

import java.text.ParseException;

public interface AuthenticationService {
    AuthenticationResponse authenticate(AuthenticationRequest authenticationRequest);
    IntrospectResponse introspect(IntrospectRequest request) throws JOSEException, ParseException;
    void logout(LogoutRequest request) throws ParseException, JOSEException;
    AuthenticationResponse refreshToken(RefreshRequest request) throws ParseException, JOSEException;
}
