package com.hostel.hostel_management;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ComplaintController {

    @Autowired
    private ComplaintRepository complaintRepository;

    @GetMapping("/complaint")
    public String showComplaintForm(Model model) {
        model.addAttribute("complaint", new Complaint());
        return "complaint-form";
    }

    @PostMapping("/save-complaint")
    public String saveComplaint(Complaint complaint) {
        complaintRepository.save(complaint);
        return "redirect:/view-complaints";
    }

    @GetMapping("/view-complaints")
    public String viewComplaints(Model model) {
        model.addAttribute("complaints", complaintRepository.findAll());
        return "view-complaints";
    }
}