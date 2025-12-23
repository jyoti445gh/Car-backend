package Car.Rental.System.Car.Rental.System.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;

import org.springframework.stereotype.Repository;

import Car.Rental.System.Car.Rental.System.config.DBConnection;
import Car.Rental.System.Car.Rental.System.model.Admin;

@Repository
public class AdminDAO {

    public int save(Admin a) throws Exception {
        String sql = "{CALL addAdmin(?, ?)}";

        Connection con = DBConnection.getConnection();
        CallableStatement cs = con.prepareCall(sql);

        cs.setInt(1, a.getUserId());
        cs.setString(2, a.getRole());

        boolean result = cs.execute();

        if (result) {
            ResultSet rs = cs.getResultSet();
            if (rs.next()) {
                return rs.getInt("admin_id");
            }
        }

        return -1;
    }
}
