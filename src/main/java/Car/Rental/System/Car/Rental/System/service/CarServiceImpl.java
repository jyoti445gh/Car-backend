package Car.Rental.System.Car.Rental.System.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import Car.Rental.System.Car.Rental.System.dao.CarDAO;
import Car.Rental.System.Car.Rental.System.dto.CarRequest;
import Car.Rental.System.Car.Rental.System.dto.CarResponse;
import Car.Rental.System.Car.Rental.System.model.Car;

@Service
public class CarServiceImpl implements CarService {

    private final CarDAO carDAO = new CarDAO();

        @Override
        public String addCar(CarRequest request) {
            try {
                Car car = new Car();

                car.setBrand(request.getBrand());
                car.setModel(request.getModel());
                car.setYear(request.getYear());
                car.setSeatingCapacity(request.getSeatingCapacity());
                car.setFuelType(request.getFuelType());
                car.setDailyRentedPrice(request.getDailyRentedPrice());
                car.setAvailabilityStatus(request.getAvailabilityStatus());

                int id = carDAO.save(car);
                return (id > 0) ? "Car added successfully" : "Failed to add car";

            } catch (Exception e) {
                e.printStackTrace();
                return "Error adding car";
            }
        }

    @Override
    public String updateCar(int id, CarRequest request) {
        try {
            Car car = carDAO.findById(id);
            if (car == null) return "Car not found";

            car.setBrand(request.getBrand());
            car.setModel(request.getModel());
            car.setYear(request.getYear());
            car.setSeatingCapacity(request.getSeatingCapacity());
            car.setFuelType(request.getFuelType());
            car.setDailyRentedPrice(request.getDailyRentedPrice());
            car.setAvailabilityStatus(request.getAvailabilityStatus());

            boolean updated = carDAO.update(car);
            return updated ? "Car updated successfully" : "Failed to update";

        } catch (Exception e) {
            e.printStackTrace();
            return "Error updating car";
        }
    }

    @Override
    public String deleteCar(int id) {
        try {
            boolean deleted = carDAO.delete(id);
            return deleted ? "Car deleted" : "Car not found";

        } catch (Exception e) {
            e.printStackTrace();
            return "Error deleting car";
        }
    }

    @Override
    public CarResponse getCarById(int id) {
       try {
         Car car = carDAO.findById(id);

        if (car == null) return null;

        CarResponse res = new CarResponse();
        res.setCarId(car.getCarId());
        res.setBrand(car.getBrand());
        res.setModel(car.getModel());
        res.setYear(car.getYear());
        res.setSeatingCapacity(car.getSeatingCapacity());
        res.setFuelType(car.getFuelType());
        res.setDailyRentedPrice(car.getDailyRentedPrice());
        res.setAvailabilityStatus(car.getAvailabilityStatus());

        return res;
       } catch (Exception e) {
        // TODO: handle exception
         e.printStackTrace();
            return null;
       }
    }

    @Override
    public List<CarResponse> getAllCars() {
        try {
            return carDAO.findAll().stream().map(car -> {
                CarResponse res = new CarResponse();
                res.setCarId(car.getCarId());
                res.setBrand(car.getBrand());
                res.setModel(car.getModel());
                res.setYear(car.getYear());
                res.setSeatingCapacity(car.getSeatingCapacity());
                res.setFuelType(car.getFuelType());
                res.setDailyRentedPrice(car.getDailyRentedPrice());
                res.setAvailabilityStatus(car.getAvailabilityStatus());
                return res;
            }).collect(Collectors.toList());

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

@Override
public List<CarResponse> getAvailableCars() {
    try {
        return carDAO.findAvailableCars().stream().map(car -> {

            CarResponse res = new CarResponse();
            res.setCarId(car.getCarId());
            res.setBrand(car.getBrand());
            res.setModel(car.getModel());
            res.setYear(car.getYear());
            res.setSeatingCapacity(car.getSeatingCapacity());
            res.setFuelType(car.getFuelType());
            res.setDailyRentedPrice(car.getDailyRentedPrice());
            res.setAvailabilityStatus(car.getAvailabilityStatus());

            return res;

        }).collect(Collectors.toList());

    } catch (Exception e) {
        e.printStackTrace();
        return null;  // or return Collections.emptyList();
    }
}

}
