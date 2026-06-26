package com.hostel.hostel_management;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class VisitorController {

    @Autowired
    private VisitorRepository visitorRepository;

    @GetMapping("/visitor-entry")
    public String showVisitorForm(Model model) {
        model.addAttribute("visitor", new Visitor());
        return "visitor-entry";
    }

    @PostMapping("/save-visitor")
    public String saveVisitor(Visitor visitor) {
        visitorRepository.save(visitor);
        return "redirect:/view-visitors";
    }

    @GetMapping("/view-visitors")
    public String viewVisitors(Model model) {
        model.addAttribute("visitors", visitorRepository.findAll());
        return "view-visitors";
    }
}