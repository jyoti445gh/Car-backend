package Car.Rental.System.Car.Rental.System.model;

import lombok.Data;

@Data
public class Reservation {
    private int reservationId;
    private int userId;
    private int carId;
    private int paymentId;
    private String startDate;   
    private String endDate;    
    private String status;
}
