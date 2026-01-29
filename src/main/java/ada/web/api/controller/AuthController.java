package ada.web.api.controller;

import ada.web.api.domain.dtos.request.LoginRequest;
import ada.web.api.domain.dtos.request.CreateUserRequest;
import ada.web.api.domain.dtos.request.RefreshTokenRequest;
import ada.web.api.domain.exceptions.UsernameInUseException;
import ada.web.api.domain.exceptions.WrongPasswordException;
import ada.web.api.application.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URISyntaxException;

@RestController()
@RequestMapping("/auth")
public class AuthController {
    private final UserService service;

    public AuthController(UserService service) {
        this.service = service;
    }

    @PostMapping(path = "/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) throws WrongPasswordException {
        return service.login(request);
    }

    @PostMapping(path = "/user")
    public ResponseEntity<?> user(@RequestBody CreateUserRequest request) throws URISyntaxException, UsernameInUseException {
        return service.createUser(request);
    }

    @PostMapping(path = "/refresh")
    public ResponseEntity<?> refresh(@RequestBody RefreshTokenRequest request) {
        return service.refreshToken(request.token());
    }
}
