package Car.Rental.System.Car.Rental.System.model;

import lombok.Data;

@Data
public class CarTransaction {
    private int transactionId;
    private int userId;
    private int carId;
    private String date;
    private String time;
    private String isRented;
    private String isReceived;
}
