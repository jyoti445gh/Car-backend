package Car.Rental.System.Car.Rental.System.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Car.Rental.System.Car.Rental.System.dto.AdminRegisterRequest;
import Car.Rental.System.Car.Rental.System.dto.LoginDTO;
import Car.Rental.System.Car.Rental.System.dto.LoginResponse;
import Car.Rental.System.Car.Rental.System.dto.RegisterRequest;
import Car.Rental.System.Car.Rental.System.service.AuthService;

@RestController
@RequestMapping("/auth")

public class AuthController {

    private final AuthService authService;  

    public AuthController(AuthService authService) {  
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/register-admin")
    public ResponseEntity<String> registerAdmin(@RequestBody AdminRegisterRequest req) {
        System.out.println("In controller:"+req);
        return ResponseEntity.ok(authService.registerAdmin(req));
    }


    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginDTO request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
