package Car.Rental.System.Car.Rental.System.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import Car.Rental.System.Car.Rental.System.config.DBConnection;
import Car.Rental.System.Car.Rental.System.model.User;

@Repository
public class UserDAO {

    // INSERT NEW USER USING STORED PROCEDURE
    public int save(User user) throws Exception {
        String sql = "{ CALL registerUser(?, ?, ?, ?, ?, ?, ?) }";
        Connection con = DBConnection.getConnection();

        CallableStatement cs = con.prepareCall(sql);

        cs.setString(1, user.getFname());
        cs.setString(2, user.getLname());
        cs.setString(3, user.getEmail());
        cs.setString(4, user.getPassword());
        cs.setString(5, user.getContactNo());
        cs.setString(6, user.getUserType());

        cs.registerOutParameter(7, Types.INTEGER);

        cs.execute();

        return cs.getInt(7);
    }

    // FIND BY EMAIL
    public User findByEmail(String email) throws Exception {
        String sql = "{ CALL getUserByEmail(?) }";
        Connection con = DBConnection.getConnection();
        CallableStatement cs = con.prepareCall(sql);

        cs.setString(1, email);

        ResultSet rs = cs.executeQuery();
        if (rs.next()) {
            User user = new User();
            user.setUserId(rs.getInt("user_id"));
            user.setFname(rs.getString("fname"));
            user.setLname(rs.getString("lname"));
            user.setEmail(rs.getString("email"));
            user.setPassword(rs.getString("password"));
            user.setContactNo(rs.getString("contact_no"));
            user.setUserType(rs.getString("user_type"));
            return user;
        }
        return null;
    }

    // FIND USER BY ID
    public User findById(int id) throws Exception {
        String sql = "{ CALL getUserById(?) }";
        Connection con = DBConnection.getConnection();
        CallableStatement cs = con.prepareCall(sql);

        cs.setInt(1, id);

        ResultSet rs = cs.executeQuery();
        if (rs.next()) {
            User user = new User();
            user.setUserId(rs.getInt("user_id"));
            user.setFname(rs.getString("fname"));
            user.setLname(rs.getString("lname"));
            user.setEmail(rs.getString("email"));
            user.setPassword(rs.getString("password"));
            user.setContactNo(rs.getString("contact_no"));
            user.setUserType(rs.getString("user_type"));
            return user;
        }
        return null;
    }

    // GET ALL USERS
    public List<User> findAll() throws Exception {
        String sql = "{ CALL getAllUsers() }";
        Connection con = DBConnection.getConnection();
        CallableStatement cs = con.prepareCall(sql);

        ResultSet rs = cs.executeQuery();
        List<User> list = new ArrayList<>();

        while (rs.next()) {
            User user = new User();
            user.setUserId(rs.getInt("user_id"));
            user.setFname(rs.getString("fname"));
            user.setLname(rs.getString("lname"));
            user.setEmail(rs.getString("email"));
            user.setPassword(rs.getString("password"));
            user.setContactNo(rs.getString("contact_no"));
            user.setUserType(rs.getString("user_type"));
            list.add(user);
        }

        return list;
    }

    // UPDATE USER
    public boolean update(User user) throws Exception {
        String sql = "{ CALL updateUser(?, ?, ?, ?, ?) }";
        Connection con = DBConnection.getConnection();

        CallableStatement cs = con.prepareCall(sql);
        cs.setInt(1, user.getUserId());
        cs.setString(2, user.getFname());
        cs.setString(3, user.getLname());
        cs.setString(4, user.getEmail());
        cs.setString(5, user.getContactNo());

        return cs.executeUpdate() > 0;
    }

    // DELETE USER
    public boolean delete(int id) throws Exception {
        String sql = "{ CALL deleteUser(?) }";
        Connection con = DBConnection.getConnection();

        CallableStatement cs = con.prepareCall(sql);
        cs.setInt(1, id);

        return cs.executeUpdate() > 0;
    }
}
