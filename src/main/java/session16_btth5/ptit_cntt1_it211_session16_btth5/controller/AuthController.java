package session16_btth5.ptit_cntt1_it211_session16_btth5.controller;



import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import session16_btth5.ptit_cntt1_it211_session16_btth5.model.dto.RegisterRequest;
import session16_btth5.ptit_cntt1_it211_session16_btth5.service.AuthService;
import session16_btth5.ptit_cntt1_it211_session16_btth5.service.UserDetailServiceCustom;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
public class AuthController {

    private final AuthService authService;
    private final UserDetailServiceCustom userDetailServiceCustom;

    @PostMapping("/auth/register")
    public ResponseEntity<?> register(
            @Valid @RequestBody RegisterRequest registerRequest
            ){
        return ResponseEntity.ok().body(authService.getRegister(registerRequest));
    }

    @GetMapping("/users")
    public ResponseEntity<?> getUsers(
            @RequestParam String username
    ){
        return ResponseEntity.ok().body(userDetailServiceCustom.loadUserByUsername(username));
    }
}
