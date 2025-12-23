package Car.Rental.System.Car.Rental.System.dto;

import lombok.Data;

@Data
public class CarRequest {
    private String brand;
    private String model;
    private int year;
    private int seatingCapacity;
    private String fuelType;
    private double dailyRentedPrice;
    private String availabilityStatus; // "Available" / "Booked"
}
