package Car.Rental.System.Car.Rental.System.dto;

import lombok.Data;

@Data
public class RentCarDTO {
    private int carId;
    private int userId;
    private String paymentMode; 
    private String paymentStatus; // <--- add this
    private String startDate;
    private String endDate;
}
