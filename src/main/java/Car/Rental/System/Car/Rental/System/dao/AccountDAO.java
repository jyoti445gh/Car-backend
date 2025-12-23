package Car.Rental.System.Car.Rental.System.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Types;

import org.springframework.stereotype.Repository;

import Car.Rental.System.Car.Rental.System.config.DBConnection;
import Car.Rental.System.Car.Rental.System.model.Account;

@Repository
public class AccountDAO {

    
    // 1. CREATE ACCOUNT (Procedure)
    public int save(Account a) throws Exception {
        String sql = "{CALL InsertAccount(?, ?, ?)}";

        Connection con = DBConnection.getConnection();
        CallableStatement cs = con.prepareCall(sql);

        cs.setInt(1, a.getUserId());
        cs.setInt(2, a.getTotalRentedCars());
        cs.registerOutParameter(3, Types.INTEGER);

        cs.execute();

        return cs.getInt(3);  // return generated account_id
    }


    // 2. UPDATE TOTAL RENTED CARS
    public boolean updateRentedCars(int userId, int count) throws Exception {
        String sql = "{CALL UpdateRentedCars(?, ?)}";

        Connection con = DBConnection.getConnection();
        CallableStatement cs = con.prepareCall(sql);

        cs.setInt(1, userId);
        cs.setInt(2, count);

        return cs.executeUpdate() > 0;
    }

    // 3. GET ACCOUNT BY USER ID
    public Account findByUserId(int userId) throws Exception {
        String sql = "{CALL GetAccountByUser(?)}";

        Connection con = DBConnection.getConnection();
        CallableStatement cs = con.prepareCall(sql);

        cs.setInt(1, userId);

        ResultSet rs = cs.executeQuery();

        if (rs.next()) {
            Account a = new Account();
            a.setAccountId(rs.getInt("account_id"));
            a.setUserId(rs.getInt("user_id"));
            a.setTotalRentedCars(rs.getInt("total_rentedCars"));
            return a;
        }
        return null;
    }
}
