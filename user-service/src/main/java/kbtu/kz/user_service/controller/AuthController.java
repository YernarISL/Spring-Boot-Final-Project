package kbtu.kz.user_service.controller;

import jakarta.validation.Valid;
import kbtu.kz.user_service.domain.Role;
import kbtu.kz.user_service.domain.User;
import kbtu.kz.user_service.dto.AddRoleRequest;
import kbtu.kz.user_service.dto.AuthResponse;
import kbtu.kz.user_service.dto.LoginRequest;
import kbtu.kz.user_service.dto.RegisterRequest;
import kbtu.kz.user_service.repository.UserRepository;
import kbtu.kz.user_service.service.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.Set;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AuthenticationManager authManager, JwtService jwtService,
                          UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.authManager = authManager;
        this.jwtService = jwtService;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest req) {
        if (userRepository.existsByEmail(req.email())) {
            return ResponseEntity.badRequest().build();
        }

        User user = User.builder()
                .username(req.username())
                .email(req.email())
                .passwordHash(passwordEncoder.encode(req.password()))
                .roles(Set.of(Role.ROLE_ADMIN))
                .build();
        userRepository.save(user);

        // Auto-login after registration
        UserDetails userDetails = new org.springframework.security.core.userdetails.User(
                user.getEmail(), user.getPasswordHash(),
                Set.of(new org.springframework.security.core.authority.SimpleGrantedAuthority(Role.ROLE_ADMIN.name()))
        );
        String token = jwtService.generateToken(userDetails);
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest req) {
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.email(), req.password())
        );

        UserDetails userDetails = (UserDetails) auth.getPrincipal();
        String token = jwtService.generateToken(userDetails);
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @PutMapping("add-role")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<AuthResponse> addRole(@Valid @RequestBody AddRoleRequest request) {
        Optional<User> maybeUser = userRepository.findByUsername(request.username());

        if(maybeUser.isPresent()) {
            maybeUser.get().getRoles().add(Role.valueOf(request.role()));
            userRepository.save(maybeUser.get());

            // Auto-login after registration
            UserDetails userDetails = new org.springframework.security.core.userdetails.User(
                    maybeUser.get().getEmail(), maybeUser.get().getPasswordHash(),
                    maybeUser.get().getRoles().stream().map(role ->
                            new org.springframework.security.core.authority.SimpleGrantedAuthority(role.name())).toList()
            );
            String token = jwtService.generateToken(userDetails);
            return ResponseEntity.ok(new AuthResponse(token));
        } else {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/test")
    public String test() {
        return "User Service is Alive";
    }
}
