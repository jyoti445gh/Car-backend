package Car.Rental.System.Car.Rental.System.model;

import lombok.Data;

@Data
public class Account {
    private int accountId;
    private int userId;          // FK → User.user_id
    private int totalRentedCars;
}
