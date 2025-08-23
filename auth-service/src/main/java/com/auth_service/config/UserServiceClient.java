//package com.auth_service.config;
//
//import com.auth_service.dto.SignupRequest;
//import org.springframework.cloud.openfeign.FeignClient;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//
//@FeignClient(name="user-service", path = "/user")
//public interface UserServiceClient {
//
//    @PostMapping
//    public ResponseEntity<String> registerUser(SignupRequest signupRequest);
//}
