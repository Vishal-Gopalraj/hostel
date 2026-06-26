package com.hostel.hostel_management;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
@Controller
public class AdminController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RoomRepository roomRepository;

    @GetMapping("/admin-login")
    public String showAdminLogin() {
        return "admin-login";
    }

    @PostMapping("/admin-login")
    public String adminLogin(String username, String password) {
        if (username.equals("admin") && password.equals("admin123")) {
            return "admin-dashboard";
        } else {
            return "admin-login";
        }
    }

    @GetMapping("/admin-dashboard")
    public String showAdminDashboard() {
        return "admin-dashboard";
    }

    @GetMapping("/view-students")
    public String viewStudents(Model model) {
        model.addAttribute("students", studentRepository.findAll());
        return "view-students";
    }

    

    @PostMapping("/add-room")
    public String addRoom(Room room) {
        roomRepository.save(room);
        return "redirect:/view-rooms";
    }

    @GetMapping("/view-rooms")
    public String viewRooms(Model model) {
        model.addAttribute("rooms", roomRepository.findAll());
        return "view-rooms";
    }
}