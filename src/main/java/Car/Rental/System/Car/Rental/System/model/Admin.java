package Car.Rental.System.Car.Rental.System.model;

import lombok.Data;

@Data
public class Admin {
    private int adminId;
    private int userId;
    private String role; // "ADMIN"
}
