package com.detour.api.bookings; // 👈 Tells Java it lives inside bookings.dto subfolder

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long attractionId;
    private String fullName;
    private String phone;
    private String email;
    private String visitDate;
    private Integer visitors;
    private String paymentGateway;
    private BigDecimal totalPaid;
    private BigDecimal commissionRetained; // 👈 BookingService reads this field
    private BigDecimal guidePayout;         // 👈 BookingService reads this field

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getAttractionId() { return attractionId; }
    public void setAttractionId(Long attractionId) { this.attractionId = attractionId; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getVisitDate() { return visitDate; }
    public void setVisitDate(String visitDate) { this.visitDate = visitDate; }
    public Integer getVisitors() { return visitors; }
    public void setVisitors(Integer visitors) { this.visitors = visitors; }
    public String getPaymentGateway() { return paymentGateway; }
    public void setPaymentGateway(String paymentGateway) { this.paymentGateway = paymentGateway; }
    public BigDecimal getTotalPaid() { return totalPaid; }
    public void setTotalPaid(BigDecimal totalPaid) { this.totalPaid = totalPaid; }
    public BigDecimal getCommissionRetained() { return commissionRetained; }
    public void setCommissionRetained(BigDecimal commissionRetained) { this.commissionRetained = commissionRetained; }
    public BigDecimal getGuidePayout() { return guidePayout; }
    public void setGuidePayout(BigDecimal guidePayout) { this.guidePayout = guidePayout; }
}