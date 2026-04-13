package devansh.financial_dashboard.service;

import devansh.financial_dashboard.entity.User;
import devansh.financial_dashboard.repository.UserRepository;
import devansh.financial_dashboard.security.RoleEnum;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ================= CREATE USER =================
    public User createUser(String username, String password, RoleEnum role) {

        if (userRepository.findByUsername(username).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(role);
        user.setActive(true);

        return userRepository.save(user);
    }

    // ================= GET ALL USERS =================
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ================= GET USER BY ID =================
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // ================= UPDATE ROLE =================
    public User updateUserRole(Long id, RoleEnum role) {

        User user = getUserById(id);
        user.setRole(role);

        return userRepository.save(user);
    }

    // ================= ACTIVATE / DEACTIVATE =================
    public User updateUserStatus(Long id, boolean status) {

        User user = getUserById(id);
        user.setActive(status);

        return userRepository.save(user);
    }

    // ================= DELETE =================
    public void deleteUser(Long id) {
        User user = getUserById(id);
        userRepository.delete(user);
    }
}