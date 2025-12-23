package Car.Rental.System.Car.Rental.System.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import Car.Rental.System.Car.Rental.System.config.DBConnection;
import Car.Rental.System.Car.Rental.System.model.Car;

@Repository
public class CarDAO {

    public int save(Car car) throws Exception {
        String sql = "{CALL addCar(?, ?, ?, ?, ?, ?, ?)}";
        Connection con = DBConnection.getConnection();
        CallableStatement cs = con.prepareCall(sql);

        cs.setString(1, car.getBrand());
        cs.setString(2, car.getModel());
        cs.setInt(3, car.getYear());
        cs.setInt(4, car.getSeatingCapacity());
        cs.setString(5, car.getFuelType());
        cs.setDouble(6, car.getDailyRentedPrice());
        cs.setString(7, car.getAvailabilityStatus());

        boolean result = cs.execute();
        if (result) {
            ResultSet rs = cs.getResultSet();
            if (rs.next()) return rs.getInt("car_id");
        }
        return -1;
    }


    // UPDATE CAR
    public boolean update(Car car) throws Exception {
        String sql = "{CALL updateCar(?, ?, ?, ?, ?, ?, ?, ?)}";
        Connection con = DBConnection.getConnection();
        CallableStatement cs = con.prepareCall(sql);

        cs.setString(1, car.getBrand());
        cs.setString(2, car.getModel());
        cs.setInt(3, car.getYear());
        cs.setInt(4, car.getSeatingCapacity());
        cs.setString(5, car.getFuelType());
        cs.setDouble(6, car.getDailyRentedPrice());
        cs.setString(7, car.getAvailabilityStatus());
        cs.setInt(8, car.getCarId());

        return cs.executeUpdate() > 0;
    }


    // DELETE CAR
    public boolean delete(int carId) throws Exception {
        String sql = "{CALL deleteCar(?)}";
        Connection con = DBConnection.getConnection();
        CallableStatement cs = con.prepareCall(sql);

        cs.setInt(1, carId);
        return cs.executeUpdate() > 0;
    }


    // FIND AVAILABLE CARS
    public List<Car> findAvailableCars() throws Exception {
        String sql = "{CALL findAvailableCars()}";
        Connection con = DBConnection.getConnection();
        CallableStatement cs = con.prepareCall(sql);

        ResultSet rs = cs.executeQuery();

        List<Car> list = new ArrayList<>();
        while (rs.next()) {
            Car car = new Car();
            car.setCarId(rs.getInt("car_id"));
            car.setBrand(rs.getString("brand"));
            car.setModel(rs.getString("model"));
            car.setYear(rs.getInt("year"));
            car.setSeatingCapacity(rs.getInt("seating_capacity"));
            car.setFuelType(rs.getString("fuel_type"));
            car.setDailyRentedPrice(rs.getDouble("daily_rented_price"));
            car.setAvailabilityStatus(rs.getString("availability_status"));
            list.add(car);
        }
        return list;
    }


    // FIND CAR BY ID
    public Car findById(int carId) throws Exception {
        String sql = "{CALL findCarById(?)}";
        Connection con = DBConnection.getConnection();
        CallableStatement cs = con.prepareCall(sql);

        cs.setInt(1, carId);
        ResultSet rs = cs.executeQuery();

        if (rs.next()) {
            Car car = new Car();
            car.setCarId(rs.getInt("car_id"));
            car.setBrand(rs.getString("brand"));
            car.setModel(rs.getString("model"));
            car.setYear(rs.getInt("year"));
            car.setSeatingCapacity(rs.getInt("seating_capacity"));
            car.setFuelType(rs.getString("fuel_type"));
            car.setDailyRentedPrice(rs.getDouble("daily_rented_price"));
            car.setAvailabilityStatus(rs.getString("availability_status"));
            return car;
        }
        return null;
    }


    // GET ALL CARS
    public List<Car> findAll() throws Exception {
        String sql = "{CALL findAllCars()}";
        Connection con = DBConnection.getConnection();
        CallableStatement cs = con.prepareCall(sql);

        ResultSet rs = cs.executeQuery();
        List<Car> list = new ArrayList<>();

        while (rs.next()) {
            Car car = new Car();
            car.setCarId(rs.getInt("car_id"));
            car.setBrand(rs.getString("brand"));
            car.setModel(rs.getString("model"));
            car.setYear(rs.getInt("year"));
            car.setSeatingCapacity(rs.getInt("seating_capacity"));
            car.setFuelType(rs.getString("fuel_type"));
            car.setDailyRentedPrice(rs.getDouble("daily_rented_price"));
            car.setAvailabilityStatus(rs.getString("availability_status"));
            list.add(car);
        }
        return list;
    }


    // UPDATE AVAILABILITY
    public boolean updateAvailability(int carId, String status) throws Exception {
        String sql = "{CALL updateCarAvailability(?, ?)}";
        Connection con = DBConnection.getConnection();
        CallableStatement cs = con.prepareCall(sql);

        cs.setString(1, status);
        cs.setInt(2, carId);

        return cs.executeUpdate() > 0;
    }
}
