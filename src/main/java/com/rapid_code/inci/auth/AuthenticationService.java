package com.rapid_code.inci.auth;


import com.rapid_code.inci.auth.request.AuthenticationRequest;
import com.rapid_code.inci.auth.request.RefreshRequest;
import com.rapid_code.inci.auth.request.RegistrationRequest;
import com.rapid_code.inci.auth.response.AuthenticationResponse;

public interface AuthenticationService {

    AuthenticationResponse login(AuthenticationRequest request);

    void register(RegistrationRequest request);

    AuthenticationResponse refreshToken(RefreshRequest req);
}
