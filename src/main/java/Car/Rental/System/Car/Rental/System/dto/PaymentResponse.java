package Car.Rental.System.Car.Rental.System.dto;

import lombok.Data;

@Data
public class PaymentResponse {
    private int paymentId;
    private int userId;
    private int reservationId;
    private double amount;
    private String paymentDate;
}
