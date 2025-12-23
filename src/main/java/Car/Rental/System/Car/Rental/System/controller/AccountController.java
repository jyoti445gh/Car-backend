package Car.Rental.System.Car.Rental.System.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Car.Rental.System.Car.Rental.System.dto.UserDTO;
import Car.Rental.System.Car.Rental.System.service.AccountService;

@RestController
@RequestMapping("/account")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    // Get User Profile
    @GetMapping("/{userId}/profile")
    public ResponseEntity<UserDTO> getUserProfile(@PathVariable int userId) {
        UserDTO user = accountService.getUserProfile(userId);
        return ResponseEntity.ok(user);
    }

    // Get All Payments of User
    @GetMapping("/{userId}/payments")
    public ResponseEntity<?> getPaymentsByUser(@PathVariable int userId) {
        return ResponseEntity.ok(accountService.getPaymentsByUser(userId));
    }

    // Get All Reservations of User
    @GetMapping("/bookings/{userId}")
    public ResponseEntity<?> getReservationsByUser(@PathVariable int userId) {
        return ResponseEntity.ok(accountService.getReservationsByUser(userId));
    }

    @GetMapping("/booking/{bookingId}")
    public ResponseEntity<?> getBooking(@PathVariable int bookingId) {
        return ResponseEntity.ok(accountService.getReservationsByBookingId(bookingId));
    }

    @PostMapping("/return/{bookingId}")
    public ResponseEntity<?> returnCar(@PathVariable int bookingId) {
        System.out.println("Return route ready");
        return ResponseEntity.ok(accountService.returnCar(bookingId));
    }
}
