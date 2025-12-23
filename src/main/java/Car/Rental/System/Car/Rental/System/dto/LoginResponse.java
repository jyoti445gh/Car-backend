package Car.Rental.System.Car.Rental.System.dto;

public class LoginResponse {

    private String status;
    private String message;
    private int userId;
    private String userType;
    private String fullName;   // <-- ADD THIS

    public LoginResponse() {}

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getUserType() { return userType; }
    public void setUserType(String userType) { this.userType = userType; }

    // ADD THESE TWO METHODS ⬇⬇
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
}
