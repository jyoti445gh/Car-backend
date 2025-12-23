package Car.Rental.System.Car.Rental.System.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;

import org.springframework.stereotype.Repository;

import Car.Rental.System.Car.Rental.System.config.DBConnection;
import Car.Rental.System.Car.Rental.System.model.CarTransaction;

@Repository
public class CarTransactionDAO {

    // SAVE CAR TRANSACTION USING STORED PROCEDURE
    public int save(CarTransaction t) throws Exception {

        String sql = "{CALL saveCarTransaction(?, ?, ?, ?, ?, ?)}";
        Connection con = DBConnection.getConnection();

        CallableStatement cs = con.prepareCall(sql);

        cs.setInt(1, t.getUserId());
        cs.setInt(2, t.getCarId());

        // Convert your String date/time to java.sql types
        cs.setDate(3, java.sql.Date.valueOf(t.getDate()));   // date = "2025-11-29"
        cs.setTime(4, java.sql.Time.valueOf(t.getTime()));  // time = "14:25:00"

        cs.setString(5, t.getIsRented());
        cs.setString(6, t.getIsReceived());

        boolean hasResult = cs.execute();

        if (hasResult) {
            ResultSet rs = cs.getResultSet();
            if (rs.next()) {
                return rs.getInt("transaction_id");
            }
        }

        return -1;
    }
}
