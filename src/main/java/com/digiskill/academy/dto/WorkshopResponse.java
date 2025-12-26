package com.digiskill.academy.dto;

public class WorkshopResponse {

    private Long workshopId;   // ✅ REQUIRED
    private String workshopName;
    private String startDate;
    private String duration;
    private String sessionTime;
    private String platform;
    private int seatsLeft;
    private int price;
    private String priceLabel;

    // ===== Default Constructor =====
    public WorkshopResponse() {
    }

    // ===== Getters =====
    public Long getWorkshopId() {
        return workshopId;
    }

    public String getWorkshopName() {
        return workshopName;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getDuration() {
        return duration;
    }

    public String getSessionTime() {
        return sessionTime;
    }

    public String getPlatform() {
        return platform;
    }

    public int getSeatsLeft() {
        return seatsLeft;
    }

    public int getPrice() {
        return price;
    }

    public String getPriceLabel() {
        return priceLabel;
    }

    // ===== Setters =====
    public void setWorkshopId(Long workshopId) {
        this.workshopId = workshopId;
    }

    public void setWorkshopName(String workshopName) {
        this.workshopName = workshopName;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public void setSessionTime(String sessionTime) {
        this.sessionTime = sessionTime;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public void setSeatsLeft(int seatsLeft) {
        this.seatsLeft = seatsLeft;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setPriceLabel(String priceLabel) {
        this.priceLabel = priceLabel;
    }
}
