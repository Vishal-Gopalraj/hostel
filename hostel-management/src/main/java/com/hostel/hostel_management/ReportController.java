package com.hostel.hostel_management;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ReportController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private VisitorRepository visitorRepository;

    @Autowired
    private ComplaintRepository complaintRepository;

    @GetMapping("/reports-dashboard")
    public String showReports(Model model) {

        long totalStudents = studentRepository.count();
        long totalRooms = roomRepository.count();
        long totalVisitors = visitorRepository.count();
        long totalComplaints = complaintRepository.count();

        model.addAttribute("students", totalStudents);
        model.addAttribute("rooms", totalRooms);
        model.addAttribute("visitors", totalVisitors);
        model.addAttribute("complaints", totalComplaints);

        return "reports-dashboard";
    }
}