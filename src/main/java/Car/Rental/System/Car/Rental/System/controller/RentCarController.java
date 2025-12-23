package Car.Rental.System.Car.Rental.System.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Car.Rental.System.Car.Rental.System.dto.RentCarDTO;
import Car.Rental.System.Car.Rental.System.service.RentCarService;

@RestController
@RequestMapping("/rent")
public class RentCarController {

    private final RentCarService rentCarService;

    public RentCarController(RentCarService rentCarService) {
        this.rentCarService = rentCarService;
    }

    @PostMapping("/book")
    public ResponseEntity<String> rentCar(@RequestBody RentCarDTO request) {
        try {
            System.out.println("Data from frontend: " + request);
            String result = rentCarService.createReservation(request);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error: " + e.getMessage());
        }
    }

}
