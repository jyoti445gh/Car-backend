package Car.Rental.System.Car.Rental.System.model;


import lombok.Data;
import lombok.Getter;
import  lombok.Setter;

@Data
@Getter
@Setter
public class User {
    private int userId;
    private String fname;
    private String lname;
    private String email;
    private String password;
    private String contactNo;
    private String userType;   
}