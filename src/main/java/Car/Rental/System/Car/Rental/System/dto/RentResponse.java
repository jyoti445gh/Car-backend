package Car.Rental.System.Car.Rental.System.dto;

import lombok.Data;
@Data
public class RentResponse {
    private int reservationId;
    private int carId;
    private int userId;
    private String startDate;
    private String endDate;
    private double totalPrice;
    private String status;

    private String brand;
    private String model;
    private int year;
    private int seatingCapacity;
    private String fuelType;
    private double dailyRentedPrice;
}
