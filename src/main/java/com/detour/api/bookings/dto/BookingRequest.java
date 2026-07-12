package com.detour.api.bookings.dto;

import java.math.BigDecimal;

public class BookingRequest {
    private Long attractionId;
    private String userEmail;
    private BigDecimal amount;

    // Getters and Setters
    public Long getAttractionId() { return attractionId; }
    public void setAttractionId(Long attractionId) { this.attractionId = attractionId; }
    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
}