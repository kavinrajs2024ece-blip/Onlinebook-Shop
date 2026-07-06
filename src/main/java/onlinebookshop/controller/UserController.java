package onlinebookshop.controller;

import onlinebookshop.model.User;
import onlinebookshop.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/users")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping
    public String getAllUsers(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "users/list";
    }
    
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new User());
        return "users/register";
    }
    
    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user) {
        if (userService.emailExists(user.getEmail())) {
            return "redirect:/users/register?error=Email already exists";
        }
        userService.saveUser(user);
        return "redirect:/users";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "redirect:/users";
    }
    
    // Constructor for dependency injection
    public UserController(UserService userService) {
        this.userService = userService;
    }
    
    // Default constructor
    public UserController() {}
}