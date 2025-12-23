package Car.Rental.System.Car.Rental.System.dto;

import lombok.Data;

@Data
public class RegisterRequest {

    private String fname;
    private String lname;
    private String email;
    private String password;
    private String contactNo;
    private String userType;

    // getters & setters
}
