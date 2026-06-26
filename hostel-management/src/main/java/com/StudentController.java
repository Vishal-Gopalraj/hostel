package com.hostel.hostel_management;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RoomRepository roomRepository;

    // Registration Page
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("student", new Student());
        return "register";
    }

    // Save Registration
    @PostMapping("/register")
    public String registerStudent(Student student) {

        System.out.println("NAME = " + student.getName());
        System.out.println("EMAIL = " + student.getEmail());
        System.out.println("PHONE = " + student.getPhone());
        System.out.println("DEPARTMENT = " + student.getDepartment());
        System.out.println("PASSWORD = " + student.getPassword());

        studentRepository.save(student);

        return "redirect:/register?success";
    }

    // Student Login Page
    @GetMapping("/student-login")
    public String showStudentLoginPage() {
        return "student-login";
    }

    // Student Login Check
    @PostMapping("/student-login")
    public String studentLogin(String email, String password, Model model) {

        Student student = studentRepository.findByEmail(email);

        if (student != null && student.getPassword().equals(password)) {
            model.addAttribute("student", student);
            return "student-dashboard";
        } else {
            model.addAttribute("error", "Invalid Login");
            return "student-login";
        }
    }

    // Allocate Room Page
    @GetMapping("/allocate-room/{id}")
    public String showAllocateRoom(@PathVariable Long id, Model model) {

        Student student = studentRepository.findById(id).orElse(null);

        model.addAttribute("student", student);
        model.addAttribute("rooms", roomRepository.findAll());

        return "allocate-room";
    }

    // Save Room Allocation
    @PostMapping("/allocate-room")
    public String allocateRoom(Student student) {
        studentRepository.save(student);
        return "redirect:/view-students";
    }
}