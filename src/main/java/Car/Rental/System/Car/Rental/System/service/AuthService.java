package Car.Rental.System.Car.Rental.System.service;

import Car.Rental.System.Car.Rental.System.dto.AdminRegisterRequest;
import Car.Rental.System.Car.Rental.System.dto.LoginDTO;
import Car.Rental.System.Car.Rental.System.dto.LoginResponse;
import Car.Rental.System.Car.Rental.System.dto.RegisterRequest;


public interface AuthService {
    String register(RegisterRequest request);
    String registerAdmin(AdminRegisterRequest request); 
    LoginResponse login(LoginDTO request);
}

