package Car.Rental.System.Car.Rental.System.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import Car.Rental.System.Car.Rental.System.config.DBConnection;
import Car.Rental.System.Car.Rental.System.dto.PaymentResponse;
import Car.Rental.System.Car.Rental.System.dto.RentResponse;
import Car.Rental.System.Car.Rental.System.dto.UserDTO;

@Service
public class AccountServiceImpl implements AccountService {

    // -------------------------
    // GET USER PROFILE
    // -------------------------
    @Override
    public UserDTO getUserProfile(int userId) {

        String query = "SELECT * FROM User WHERE user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                UserDTO user = new UserDTO();
                user.setUserId(rs.getInt("user_id"));
                user.setFname(rs.getString("fname"));
                user.setLname(rs.getString("lname"));
                user.setEmail(rs.getString("email"));
                user.setContactNo(rs.getString("contact_no"));
                user.setUserType(rs.getString("user_type"));

                return user;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // -------------------------
    // GET PAYMENTS BY USER
    // -------------------------
    @Override
    public List<PaymentResponse> getPaymentsByUser(int userId) {

        List<PaymentResponse> list = new ArrayList<>();

        String query = "SELECT * FROM Payment WHERE user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                PaymentResponse p = new PaymentResponse();
                p.setPaymentId(rs.getInt("payment_id"));
                p.setUserId(rs.getInt("user_id"));
                p.setReservationId(rs.getInt("reservation_id"));
                p.setAmount(rs.getDouble("amount"));
                p.setPaymentDate(rs.getString("payment_date"));

                list.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // -------------------------
    // GET RESERVATIONS BY USER
    // -------------------------
    // @Override
    // public List<RentResponse> getReservationsByUser(int userId) {

    //     List<RentResponse> list = new ArrayList<>();

    //     String query = "SELECT * FROM Reservation WHERE user_id = ?";

    //     try (Connection conn = DBConnection.getConnection();
    //          PreparedStatement stmt = conn.prepareStatement(query)) {

    //         stmt.setInt(1, userId);
    //         ResultSet rs = stmt.executeQuery();

    //         while (rs.next()) {

    //             RentResponse r = new RentResponse();
    //             r.setReservationId(rs.getInt("reservation_id"));
    //             r.setCarId(rs.getInt("car_id"));
    //             r.setUserId(rs.getInt("user_id"));
    //             r.setStartDate(rs.getString("start_date"));
    //             r.setEndDate(rs.getString("end_date"));
    //             r.setStatus(rs.getString("status"));

    //             list.add(r);
    //         }

    //     } catch (Exception e) {
    //         e.printStackTrace();
    //     }

    //     return list;
    // }


@Override
public RentResponse getReservationsByBookingId(int bookingId) {

    String query = "SELECT r.*, c.brand, c.model, c.year, c.seating_capacity, " +
            "c.fuel_type, c.daily_rented_price " +
            "FROM Reservation r " +
            "JOIN Car c ON r.car_id = c.car_id " +
            "WHERE r.reservation_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(query)) {

        stmt.setInt(1, bookingId);

        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {

            RentResponse r = new RentResponse();

            r.setReservationId(rs.getInt("reservation_id"));
            r.setUserId(rs.getInt("user_id"));
            r.setCarId(rs.getInt("car_id"));

            // Dates may be NULL, avoid LocalDate.parse crash
            String start = rs.getString("start_date");
            String end = rs.getString("end_date");

            r.setStartDate(start);
            r.setEndDate(end);
            r.setStatus(rs.getString("status"));

            r.setBrand(rs.getString("brand"));
            r.setModel(rs.getString("model"));
            r.setYear(rs.getInt("year"));
            r.setSeatingCapacity(rs.getInt("seating_capacity"));
            r.setFuelType(rs.getString("fuel_type"));
            r.setDailyRentedPrice(rs.getDouble("daily_rented_price"));

            long days = 0;

            if (start != null && end != null) {
                days = ChronoUnit.DAYS.between(
                        LocalDate.parse(start),
                        LocalDate.parse(end)
                );
            }

            r.setTotalPrice(days * r.getDailyRentedPrice());

            return r;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return null;
}

@Override
public List<RentResponse> getReservationsByUser(int userId) {
    System.out.println("REACHED TO THE BACKEND");
    List<RentResponse> list = new ArrayList<>();

    String query = "SELECT r.*, c.brand, c.model, c.year, c.seating_capacity, " +
            "c.fuel_type, c.daily_rented_price " +
            "FROM Reservation r " +
            "JOIN Car c ON r.car_id = c.car_id " +
            "WHERE r.user_id = ? AND r.status <> 'RETURNED'";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(query)) {

        stmt.setInt(1, userId);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {

            RentResponse r = new RentResponse();

            r.setReservationId(rs.getInt("reservation_id"));
            r.setUserId(rs.getInt("user_id"));
            r.setCarId(rs.getInt("car_id"));
            r.setStartDate(rs.getString("start_date"));
            r.setEndDate(rs.getString("end_date"));
            r.setStatus(rs.getString("status"));

            // Car data
            r.setBrand(rs.getString("brand"));
            r.setModel(rs.getString("model"));
            r.setYear(rs.getInt("year"));
            r.setSeatingCapacity(rs.getInt("seating_capacity"));
            r.setFuelType(rs.getString("fuel_type"));
            r.setDailyRentedPrice(rs.getDouble("daily_rented_price"));

            // Calculate total price
            if (r.getStartDate() != null && r.getEndDate() != null) {
                LocalDate start = LocalDate.parse(r.getStartDate());
                LocalDate end = LocalDate.parse(r.getEndDate());
                long days = ChronoUnit.DAYS.between(start, end);
                if (days < 1) days = 1;
                r.setTotalPrice(days * r.getDailyRentedPrice());
            }

            list.add(r);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}


@Override
public String returnCar(int bookingId) {

    String getReservation = "SELECT * FROM Reservation WHERE reservation_id = ?";
    String updateReservation = "UPDATE Reservation SET status = 'RETURNED', end_date = CURRENT_DATE WHERE reservation_id = ?";
    String updateCar = "UPDATE Car SET availability_status = 'AVAILABLE' WHERE car_id = ?";
    String updateTransaction = "UPDATE car_transaction SET isreceived = 'YES', date = CURRENT_DATE, time = CURRENT_TIME WHERE car_id = ? AND user_id = ? AND isreceived = 'NO'";
    String updateAccount = "UPDATE account SET total_rentedCars = total_rentedCars + 1 WHERE user_id = ?";

    try (Connection conn = DBConnection.getConnection()) {

        conn.setAutoCommit(false);  // Start transaction

        int carId = -1;
        int userId = -1;
        String status = "";

        // Step 1: Fetch reservation details
        try (PreparedStatement stmt = conn.prepareStatement(getReservation)) {
            stmt.setInt(1, bookingId);
            ResultSet rs = stmt.executeQuery();

            if (!rs.next()) {
                return "Booking not found";
            }

            carId = rs.getInt("car_id");
            userId = rs.getInt("user_id");
            status = rs.getString("status");
        }

        // Step 2: Prevent double return
        if ("RETURNED".equalsIgnoreCase(status)) {
            return "Car already returned earlier";
        }

        // Step 3: Update reservation status
        try (PreparedStatement stmt = conn.prepareStatement(updateReservation)) {
            stmt.setInt(1, bookingId);
            stmt.executeUpdate();
        }

        // Step 4: Update car availability
        try (PreparedStatement stmt = conn.prepareStatement(updateCar)) {
            stmt.setInt(1, carId);
            stmt.executeUpdate();
        }

        // Step 5: Update car_transaction (mark isreceived = YES)
        try (PreparedStatement stmt = conn.prepareStatement(updateTransaction)) {
            stmt.setInt(1, carId);
            stmt.setInt(2, userId);
            stmt.executeUpdate();
        }

        // Step 6: Update account table
        try (PreparedStatement stmt = conn.prepareStatement(updateAccount)) {
            stmt.setInt(1, userId);
            stmt.executeUpdate();
        }

        conn.commit(); // All good — commit transaction

        return "Car returned successfully";

    } catch (Exception e) {
        e.printStackTrace();
        return "Error returning car";
    }
}

}
