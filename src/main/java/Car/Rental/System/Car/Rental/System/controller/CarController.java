package Car.Rental.System.Car.Rental.System.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Car.Rental.System.Car.Rental.System.dto.CarRequest;
import Car.Rental.System.Car.Rental.System.dto.CarResponse;
import Car.Rental.System.Car.Rental.System.service.CarService;

@RestController
@RequestMapping("/cars")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @PostMapping
    public ResponseEntity<String> addCar(@RequestBody CarRequest request) {
        return ResponseEntity.ok(carService.addCar(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateCar(@PathVariable int id, @RequestBody CarRequest request) {
        return ResponseEntity.ok(carService.updateCar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCar(@PathVariable int id) {
        return ResponseEntity.ok(carService.deleteCar(id));
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<CarResponse> getCar(@PathVariable int id) {
        System.out.println("Reached carid:"+id);
        return ResponseEntity.ok(carService.getCarById(id));
    }

    @GetMapping
    public ResponseEntity<List<CarResponse>> getAllCars() {
        return ResponseEntity.ok(carService.getAllCars());
    }

    @GetMapping("/available")
    public ResponseEntity<List<CarResponse>> getAvailableCars() {
        return ResponseEntity.ok(carService.getAvailableCars());
    }
}
