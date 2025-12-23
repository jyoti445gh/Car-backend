package Car.Rental.System.Car.Rental.System.service;

import org.springframework.stereotype.Service;

import Car.Rental.System.Car.Rental.System.dao.AccountDAO;
import Car.Rental.System.Car.Rental.System.dao.AdminDAO;
import Car.Rental.System.Car.Rental.System.dao.UserDAO;
import Car.Rental.System.Car.Rental.System.dto.AdminRegisterRequest;
import Car.Rental.System.Car.Rental.System.dto.LoginDTO;
import Car.Rental.System.Car.Rental.System.dto.LoginResponse;
import Car.Rental.System.Car.Rental.System.dto.RegisterRequest;
import Car.Rental.System.Car.Rental.System.model.Account;
import Car.Rental.System.Car.Rental.System.model.Admin;
import Car.Rental.System.Car.Rental.System.model.User;


@Service
public class AuthServiceImpl implements AuthService {

    private UserDAO userDAO = new UserDAO();
    private AccountDAO accountDAO= new AccountDAO();
    private  AdminDAO adminDAO = new AdminDAO();

    // ------------------ REGISTER ------------------
@Override
public String register(RegisterRequest dto) {
    try {
        // Check existing email
        String email = getString(dto, "email");
        User existing = userDAO.findByEmail(email);
        if (existing != null) {
            return "Email already registered!";
        }

        // ----------------- CREATE USER -----------------
        User u = new User();
        u.setFname(getString(dto, "fname"));
        u.setLname(getString(dto, "lname"));
        u.setEmail(email);
        u.setPassword(getString(dto, "password"));
        u.setContactNo(getString(dto, "contactNo"));
        u.setUserType(getString(dto, "userType"));

        int userId = userDAO.save(u);
        if (userId <= 0) return "Registration failed";

        // ----------------- CREATE ACCOUNT -----------------
        Account account = new Account();
        account.setUserId(userId);
        account.setTotalRentedCars(0); // Initially 0
        accountDAO.save(account);

        return "User registered successfully!";

    } catch (Exception e) {
        e.printStackTrace();
        return "Error in registration";
    }
}

    // ------------------ LOGIN ------------------
    @Override
    public LoginResponse login(LoginDTO dto) {
        LoginResponse res = new LoginResponse();
        try {
            String email = getString(dto, "email");
            String password = getString(dto, "password");

            User u = userDAO.findByEmail(email);

            if (u == null) {
                res.setMessage("User not found");
                return res;
            }

            if (u.getPassword() == null || !u.getPassword().equals(password)) {
                res.setMessage("Invalid password");
                return res;
            }
            

            res.setUserId(u.getUserId());
            res.setFullName(u.getFname() + " " + u.getLname());
            res.setUserType(u.getUserType());
            res.setMessage("Login successful");

            return res;

        } catch (Exception e) {
            e.printStackTrace();
            res.setMessage("Login failed due to error");
            return res;
        }
    }
 

    @Override
    public String registerAdmin(AdminRegisterRequest dto) {
        try {
            String email = getString(dto, "email");
            User existing = userDAO.findByEmail(email);
            if (existing != null) {
                return "Email already registered!";
            }

            User u = new User();
            u.setFname(getString(dto, "fname"));
            u.setLname(getString(dto, "lname"));
            u.setEmail(email);
            u.setPassword(getString(dto, "password"));
            u.setContactNo(getString(dto, "contactNo"));
            u.setUserType(getString(dto, "userType"));
            int userId = userDAO.save(u);
            if (userId <= 0) return "Failed to create user";

            Admin admin = new Admin();
            admin.setUserId(userId);
            admin.setRole(getString(dto, "role"));

            int adminId = adminDAO.save(admin);
            if (adminId <= 0) return "Failed to create admin record";

            Account account = new Account();
            account.setUserId(userId);
            account.setTotalRentedCars(0);

            accountDAO.save(account);

            return "Admin registered successfully!";

        } catch (Exception e) {
            e.printStackTrace();
            return "Error creating admin";
        }
    }

    // Reflection helper to safely read common DTO properties when getters may be missing
    private String getString(Object dto, String name) {
        if (dto == null || name == null) return null;
        try {
            // try standard getter: getName
            String cap = name.substring(0, 1).toUpperCase() + name.substring(1);
            try {
                java.lang.reflect.Method m = dto.getClass().getMethod("get" + cap);
                Object v = m.invoke(dto);
                return v == null ? null : String.valueOf(v);
            } catch (NoSuchMethodException e) {
                // try boolean style getter: isName
                try {
                    java.lang.reflect.Method m2 = dto.getClass().getMethod("is" + cap);
                    Object v = m2.invoke(dto);
                    return v == null ? null : String.valueOf(v);
                } catch (NoSuchMethodException e2) {
                    // try direct field access
                    try {
                        java.lang.reflect.Field f = dto.getClass().getDeclaredField(name);
                        f.setAccessible(true);
                        Object v = f.get(dto);
                        return v == null ? null : String.valueOf(v);
                    } catch (NoSuchFieldException | IllegalAccessException e3) {
                        // try alternative common names
                        String[] alts = new String[] {
                            name,
                            name.replaceAll("([A-Z])", "_$1").toLowerCase(), // camelCase -> snake_case
                            name.toLowerCase(),
                            name.toUpperCase()
                        };
                        for (String alt : alts) {
                            try {
                                java.lang.reflect.Field f2 = dto.getClass().getDeclaredField(alt);
                                f2.setAccessible(true);
                                Object v2 = f2.get(dto);
                                if (v2 != null) return String.valueOf(v2);
                            } catch (Exception ex) {
                                // ignore and continue
                            }
                        }
                    }
                }
            }
        } catch (Exception ex) {
            // ignore and return null
        }
        return null;
    }
}
