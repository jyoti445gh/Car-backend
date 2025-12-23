package Car.Rental.System.Car.Rental.System.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;

import org.springframework.stereotype.Repository;

import Car.Rental.System.Car.Rental.System.config.DBConnection;
import Car.Rental.System.Car.Rental.System.model.Payment;

@Repository
public class PaymentDAO {

    // SAVE PAYMENT USING STORED PROCEDURE
    public int save(Payment p) throws Exception {
        
        String sql = "{CALL savePayment(?, ?, ?, ?, ?)}";
        Connection con = DBConnection.getConnection();

        CallableStatement cs = con.prepareCall(sql);

        cs.setInt(1, p.getUserId());
        cs.setString(2, p.getMode());
        cs.setString(3, p.getStatus());
        cs.setDate(4, new java.sql.Date(p.getDate().getTime()));
        cs.setTime(5, p.getTime());

        boolean hasResultSet = cs.execute();

        if (hasResultSet) {
            ResultSet rs = cs.getResultSet();
            if (rs.next()) {
                return rs.getInt("payment_id");   // return generated id
            }
        }

        return -1;
    }

    // GET PAYMENT BY ID
    public Payment findById(int id) throws Exception {
        String sql = "SELECT * FROM Payment WHERE payment_id = ?";
        Connection con = DBConnection.getConnection();
        java.sql.PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            Payment p = new Payment();
            p.setPaymentId(rs.getInt("payment_id"));
            p.setUserId(rs.getInt("user_id"));
            p.setMode(rs.getString("mode"));
            p.setStatus(rs.getString("status"));
            p.setDate(rs.getDate("date"));
            p.setTime(rs.getTime("time"));
            return p;
        }

        return null;
    }
}
