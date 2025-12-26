package com.digiskill.academy.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "workshops")
public class Workshop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String startDate;

    @Column(nullable = false)
    private String duration;

    @Column(nullable = false)
    private String sessionTime;

    @Column(nullable = false)
    private String platform;

    @Column(nullable = false)
    private int totalSeats;

    @Column(nullable = false)
    private int availableSeats;

    // ===== Constructors =====
    public Workshop() {
    }

    public Workshop(
            String name,
            String startDate,
            String duration,
            String sessionTime,
            String platform,
            int totalSeats
    ) {
        this.name = name;
        this.startDate = startDate;
        this.duration = duration;
        this.sessionTime = sessionTime;
        this.platform = platform;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
    }

    // ===== Business Logic =====
    public void decreaseSeat() {
        if (this.availableSeats > 0) {
            this.availableSeats--;
        }
    }

    // ===== Getters & Setters =====
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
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

    public int getTotalSeats() {
        return totalSeats;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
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

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }
}
