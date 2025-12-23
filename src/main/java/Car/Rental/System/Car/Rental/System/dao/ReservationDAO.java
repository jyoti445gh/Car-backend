package Car.Rental.System.Car.Rental.System.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import Car.Rental.System.Car.Rental.System.config.DBConnection;
import Car.Rental.System.Car.Rental.System.model.Reservation;

@Repository
public class ReservationDAO {

    // SAVE RESERVATION (Stored Procedure)
    public int save(Reservation r) throws Exception {
        String sql = "{ CALL createReservation(?, ?, ?, ?, ?, ?, ?) }";

        try (Connection con = DBConnection.getConnection();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, r.getUserId());
            cs.setInt(2, r.getCarId());
            cs.setInt(3, r.getPaymentId());
            cs.setString(4, r.getStartDate());
            cs.setString(5, r.getEndDate());
            cs.setString(6, r.getStatus());

            cs.registerOutParameter(7, Types.INTEGER);

            cs.execute();
            return cs.getInt(7);
        }
    }

    // FIND BY ID
    public Reservation findById(int id) throws Exception {
        String sql = "{ CALL getReservationById(?) }";

        try (Connection con = DBConnection.getConnection();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, id);

            ResultSet rs = cs.executeQuery();

            if (rs.next()) {
                Reservation r = new Reservation();
                r.setReservationId(rs.getInt("reservation_id"));
                r.setUserId(rs.getInt("user_id"));
                r.setCarId(rs.getInt("car_id"));
                r.setPaymentId(rs.getInt("payment_id"));
                r.setStartDate(rs.getString("start_date"));
                r.setEndDate(rs.getString("end_date"));
                r.setStatus(rs.getString("status"));
                return r;
            }
        }
        return null;
    }

    // GET ALL RESERVATIONS
    public List<Reservation> findAll() throws Exception {
        String sql = "{ CALL getAllReservations() }";

        List<Reservation> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             CallableStatement cs = con.prepareCall(sql);
             ResultSet rs = cs.executeQuery()) {

            while (rs.next()) {
                Reservation r = new Reservation();
                r.setReservationId(rs.getInt("reservation_id"));
                r.setUserId(rs.getInt("user_id"));
                r.setCarId(rs.getInt("car_id"));
                r.setPaymentId(rs.getInt("payment_id"));
                r.setStartDate(rs.getString("start_date"));
                r.setEndDate(rs.getString("end_date"));
                r.setStatus(rs.getString("status"));
                list.add(r);
            }
        }

        return list;
    }

    // UPDATE STATUS
    public boolean updateStatus(int reservationId, String status) throws Exception {
        String sql = "{ CALL updateReservationStatus(?, ?) }";

        try (Connection con = DBConnection.getConnection();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, reservationId);
            cs.setString(2, status);

            return cs.executeUpdate() > 0;
        }
    }

    // DELETE RESERVATION
    public boolean delete(int reservationId) throws Exception {
        String sql = "{ CALL deleteReservation(?) }";

        try (Connection con = DBConnection.getConnection();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, reservationId);
            return cs.executeUpdate() > 0;
        }
    }

    // FIND BY USER ID
    public List<Reservation> findByUserId(int userId) throws Exception {
        String sql = "{ CALL getReservationsByUser(?) }";

        List<Reservation> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, userId);

            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                Reservation r = new Reservation();
                r.setReservationId(rs.getInt("reservation_id"));
                r.setUserId(rs.getInt("user_id"));
                r.setCarId(rs.getInt("car_id"));
                r.setPaymentId(rs.getInt("payment_id"));
                r.setStartDate(rs.getString("start_date"));
                r.setEndDate(rs.getString("end_date"));
                r.setStatus(rs.getString("status"));
                list.add(r);
            }
        }

        return list;
    }
}
