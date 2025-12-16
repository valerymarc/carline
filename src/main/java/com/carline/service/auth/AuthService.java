package com.carline.service.auth;

import com.carline.dto.SignupRequest;
import com.carline.dto.UserDTO;

public interface AuthService {

	Boolean hasUserWithEmail(String email);
	
	UserDTO signup(SignupRequest signupRequest);
}
