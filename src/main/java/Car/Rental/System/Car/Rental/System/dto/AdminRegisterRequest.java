package Car.Rental.System.Car.Rental.System.dto;

import lombok.Data;

@Data
public class AdminRegisterRequest {
    private String fname;
    private String lname;
    private String email;
    private String password;
    private String contactNo;
    private String userType;
    private String role;  // ADMIN
}
