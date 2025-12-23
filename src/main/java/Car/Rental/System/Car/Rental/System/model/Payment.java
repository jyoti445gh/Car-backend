package Car.Rental.System.Car.Rental.System.model;


import java.sql.Time;
import java.util.Date;


public class Payment {

    private int paymentId;
    private int userId;
    private String mode;
    private String status;
    private Date date; // java.util.Date for date and time component
    private Time time; // java.sql.Time for time component (Note: java.time package is often preferred in modern Java)

    public Payment() {
        // Initialize fields if necessary
    }

    public Payment(int paymentId, int userId, String mode, String status, Date date, Time time) {
        this.paymentId = paymentId;
        this.userId = userId;
        this.mode = mode;
        this.status = status;
        this.date = date;
        this.time = time;
    }

    // --- Getter Methods ---

    public int getPaymentId() {
        return paymentId;
    }

    public int getUserId() {
        return userId;
    }

    public String getMode() {
        return mode;
    }

    public String getStatus() {
        return status;
    }

    public Date getDate() {
        return date;
    }

    public Time getTime() {
        return time;
    }

    // --- Setter Methods ---

    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public void setTime(Time time) {
        this.time = time;
    }
}