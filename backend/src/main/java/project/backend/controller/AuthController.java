package project.backend.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import project.backend.dto.*;
import project.backend.services.AuthService;
import project.backend.services.UserService;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController
{
    private final AuthService authService;
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponseDto> register(@Valid @RequestBody RegisterReqDto registerReqDto)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(registerReqDto));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@Valid @RequestBody LoginReqDto loginReqDto)
    {
        return ResponseEntity.ok(authService.login(loginReqDto));
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponseDto> refresh(@Valid @RequestBody RefreshTokenDto refreshTokenDto)
    {
        return ResponseEntity.ok(authService.refresh(refreshTokenDto.refreshToken()));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@RequestBody(required = false) RefreshTokenDto request)
    {
        if (request != null && request.refreshToken() != null)
        {
            authService.logout(request.refreshToken());
        }
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponseDto> me(@AuthenticationPrincipal UserDetails userDetails)
    {
        return ResponseEntity.ok(userService.getUserResponseByEmail(userDetails.getUsername()));
    }
}
