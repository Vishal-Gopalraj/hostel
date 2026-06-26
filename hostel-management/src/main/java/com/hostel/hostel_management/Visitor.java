package com.hostel.hostel_management;

import jakarta.persistence.*;

@Entity
public class Visitor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String visitorName;
    private String studentName;
    private String purpose;
    private String visitDate;

    public Visitor() {
    }

    public Visitor(Long id, String visitorName, String studentName, String purpose, String visitDate) {
        this.id = id;
        this.visitorName = visitorName;
        this.studentName = studentName;
        this.purpose = purpose;
        this.visitDate = visitDate;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getVisitorName() { return visitorName; }
    public void setVisitorName(String visitorName) { this.visitorName = visitorName; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }

    public String getVisitDate() { return visitDate; }
    public void setVisitDate(String visitDate) { this.visitDate = visitDate; }
}