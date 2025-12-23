package Car.Rental.System.Car.Rental.System.service;

import java.sql.Date;
import java.sql.Time;

import org.springframework.stereotype.Service;

import Car.Rental.System.Car.Rental.System.dao.AccountDAO;
import Car.Rental.System.Car.Rental.System.dao.CarDAO;
import Car.Rental.System.Car.Rental.System.dao.CarTransactionDAO;
import Car.Rental.System.Car.Rental.System.dao.PaymentDAO;
import Car.Rental.System.Car.Rental.System.dao.ReservationDAO;
import Car.Rental.System.Car.Rental.System.dto.RentCarDTO;
import Car.Rental.System.Car.Rental.System.model.Account;
import Car.Rental.System.Car.Rental.System.model.Car;
import Car.Rental.System.Car.Rental.System.model.CarTransaction;
import Car.Rental.System.Car.Rental.System.model.Payment;
import Car.Rental.System.Car.Rental.System.model.Reservation;

@Service
public class RentCarServiceImpl implements RentCarService {

    private CarDAO carDAO = new CarDAO();
    private PaymentDAO paymentDAO = new PaymentDAO();
    private ReservationDAO reservationDAO = new ReservationDAO();
    private CarTransactionDAO transactionDAO = new CarTransactionDAO();

    // @Override
    // public String createReservation(RentCarDTO dto) throws Exception {

    //     // STEP 1: FIND CAR
    //     Car car = carDAO.findById(dto.getCarId());
    //     if (car == null)
    //         return "Car not found";

    //     if (!car.getAvailabilityStatus().equalsIgnoreCase("AVAILABLE"))
    //         return "Car is not available";

    //     // STEP 2: CREATE PROPER SQL DATE & TIME
    //     Date sqlDate = new Date(System.currentTimeMillis());
    //     Time sqlTime = new Time(System.currentTimeMillis());

    //     // STEP 3: CREATE PAYMENT
    //     Payment payment = new Payment();
    //     payment.setUserId(dto.getUserId());
    //     payment.setMode(dto.getPaymentMode() != null ? dto.getPaymentMode() : "ONLINE");
    //     // payment.setStatus(dto.getPaymentStatus() != null ? dto.getPaymentStatus() : "Completed");
    //     payment.setStatus("Completed");

    //     payment.setDate(sqlDate);
    //     payment.setTime(sqlTime);

    //     int paymentId = paymentDAO.save(payment);
    //     if (paymentId <= 0)
    //         return "Payment failed";

    //     // STEP 4: CREATE RESERVATION
    //     Reservation reservation = new Reservation();
    //     reservation.setUserId(dto.getUserId());
    //     reservation.setCarId(dto.getCarId());
    //     reservation.setPaymentId(paymentId);
    //     reservation.setStartDate(dto.getStartDate());
    //     reservation.setEndDate(dto.getEndDate());
    //     reservation.setStatus("Complete");
        

    //     int reservationId = reservationDAO.save(reservation);

    //     // STEP 5: UPDATE CAR STATUS
    //     carDAO.updateAvailability(dto.getCarId(), "RENTED");

    //     // STEP 6: LOG TRANSACTION
    //     CarTransaction trans = new CarTransaction();
    //     trans.setUserId(dto.getUserId());
    //     trans.setCarId(dto.getCarId());
    //     trans.setDate(sqlDate.toString());
    //     trans.setTime(sqlTime.toString());
    //     trans.setIsRented("Yes");
    //     trans.setIsReceived("No");

    //     transactionDAO.save(trans);

    //     return "Car rented successfully! Reservation ID: " + reservationId;
    // }


    @Override
public String createReservation(RentCarDTO dto) throws Exception {
    AccountDAO accountDAO  = new AccountDAO();
    // STEP 1: FIND CAR
    Car car = carDAO.findById(dto.getCarId());
    if (car == null)
        return "Car not found";

    if (!car.getAvailabilityStatus().equalsIgnoreCase("AVAILABLE"))
        return "Car is not available";

    // STEP 2: CREATE PROPER SQL DATE & TIME
    Date sqlDate = new Date(System.currentTimeMillis());
    Time sqlTime = new Time(System.currentTimeMillis());

    // STEP 3: CREATE PAYMENT
    Payment payment = new Payment();
    payment.setUserId(dto.getUserId());
    payment.setMode(dto.getPaymentMode() != null ? dto.getPaymentMode() : "ONLINE");
    payment.setStatus("Completed");
    payment.setDate(sqlDate);
    payment.setTime(sqlTime);

    int paymentId = paymentDAO.save(payment);
    if (paymentId <= 0)
        return "Payment failed";

    // STEP 4: CREATE RESERVATION
    Reservation reservation = new Reservation();
    reservation.setUserId(dto.getUserId());
    reservation.setCarId(dto.getCarId());
    reservation.setPaymentId(paymentId);
    reservation.setStartDate(dto.getStartDate());
    reservation.setEndDate(dto.getEndDate());
    reservation.setStatus("Complete");

    int reservationId = reservationDAO.save(reservation);

    // STEP 5: UPDATE CAR STATUS
    carDAO.updateAvailability(dto.getCarId(), "RENTED");

    // STEP 6: LOG TRANSACTION
    CarTransaction trans = new CarTransaction();
    trans.setUserId(dto.getUserId());
    trans.setCarId(dto.getCarId());
    trans.setDate(sqlDate.toString());
    trans.setTime(sqlTime.toString());
    trans.setIsRented("Yes");
    trans.setIsReceived("No");

    transactionDAO.save(trans);

    // ---------------- STEP 7: UPDATE ACCOUNT ----------------
    Account account = accountDAO.findByUserId(dto.getUserId());
    if (account == null) {
        // User has no account record yet
        account = new Account();
        account.setUserId(dto.getUserId());
        account.setTotalRentedCars(1);
        accountDAO.save(account);
    } else {
        // Increment total rented cars
        account.setTotalRentedCars(account.getTotalRentedCars() + 1);
        accountDAO.save(account);
    }

    return "Car rented successfully! Reservation ID: " + reservationId;
}


}
