package Car.Rental.System.Car.Rental.System.service;

import java.util.List;

import org.springframework.stereotype.Service;

import Car.Rental.System.Car.Rental.System.dto.CarRequest;
import Car.Rental.System.Car.Rental.System.dto.CarResponse;

@Service
public interface CarService {
    String addCar(CarRequest request);
    String updateCar(int id, CarRequest request);
    String deleteCar(int id);
    CarResponse getCarById(int id);
    List<CarResponse> getAllCars();
    List<CarResponse> getAvailableCars();
}
