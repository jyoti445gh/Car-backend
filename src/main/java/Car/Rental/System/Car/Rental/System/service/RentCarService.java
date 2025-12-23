package Car.Rental.System.Car.Rental.System.service;

import Car.Rental.System.Car.Rental.System.dto.RentCarDTO;

public interface RentCarService {
    String createReservation(RentCarDTO request) throws Exception;
}
