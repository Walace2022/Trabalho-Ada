package ada.web.api.application.services;

import ada.web.api.utils.JwtUtil;
import ada.web.api.domain.entities.User;
import ada.web.api.domain.dtos.request.LoginRequest;
import ada.web.api.domain.dtos.request.CreateUserRequest;
import ada.web.api.domain.exceptions.UsernameInUseException;
import ada.web.api.domain.exceptions.WrongPasswordException;
import ada.web.api.data.repository.UserRepository;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.URISyntaxException;

@Service
public class UserService implements UserDetailsService {
    private final JwtUtil jwtUtil = new JwtUtil();
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado: " + username));
    }

    public ResponseEntity<?> login(LoginRequest req) throws WrongPasswordException {
        var user = userRepository
                .findByUsername(req.username())
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado: " + req.username()));

        if(!user.getPassword().equals(req.password()))
            throw new WrongPasswordException();

        var token = jwtUtil.generateToken(req.username());

        return ResponseEntity
                .noContent()
                .headers(generateAuthHeader(token))
                .build();
    }
    public ResponseEntity<?> createUser(CreateUserRequest req) throws UsernameInUseException, URISyntaxException {
        var user = userRepository
                .findByUsername(req.username());

        if(user.isPresent())
            throw new UsernameInUseException();

        var newUser = new User(req.username(), req.password());

        newUser = userRepository.save(newUser);

        var token = jwtUtil.generateToken(newUser.getUsername());

        return ResponseEntity
                .created(new URI(newUser.getClass().getName()))
                .headers(generateAuthHeader(token))
                .build();
    }

    public ResponseEntity<?> refreshToken(String token){
        var newToken = jwtUtil.refreshToken(token);

        return ResponseEntity
                .noContent()
                .headers(generateAuthHeader(newToken))
                .build();
    }


    private HttpHeaders generateAuthHeader(String token){
        var headers = new HttpHeaders();
        headers.add("authorization", token);
        return headers;
    }


}