package Car.Rental.System.Car.Rental.System.service;

import java.util.List;

import Car.Rental.System.Car.Rental.System.dto.PaymentResponse;
import Car.Rental.System.Car.Rental.System.dto.RentResponse;
import Car.Rental.System.Car.Rental.System.dto.UserDTO;

public interface AccountService {

    List<PaymentResponse> getPaymentsByUser(int userId);

    List<RentResponse> getReservationsByUser(int userId);
    RentResponse getReservationsByBookingId(int bookingId);

    UserDTO getUserProfile(int userId);
    String returnCar(int bookingId);


}
