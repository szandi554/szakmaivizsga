package com.example;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Berles {
    private int uid;
    private int chefId;
    private LocalDate startDate;
    private LocalDate endDate;
    private double dailyRate;
    private String name;
    private String cuisine;

    public Berles(int uid, int chefId, LocalDate startDate, LocalDate endDate, double dailyRate, String name, String cuisine) {
        this.uid = uid;
        this.chefId = chefId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.dailyRate = dailyRate;
        this.name = name;
        this.cuisine = cuisine;
    }

    public double getTotalPrice() {
        long days = ChronoUnit.DAYS.between(startDate, endDate) + 1;
        return days * dailyRate;
    }


    public boolean overlapsWithMonth(int month) {
        LocalDate monthStart = LocalDate.of(2025, month, 1);
        LocalDate monthEnd = monthStart.withDayOfMonth(monthStart.lengthOfMonth());
        
        return !startDate.isAfter(monthEnd) && !endDate.isBefore(monthStart);
    }

    public int getUid() { return uid; }
    public int getChefId() { return chefId; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public double getDailyRate() { return dailyRate; }
    public String getName() { return name; }
    public String getCuisine() { return cuisine; }

    public long getDurationInDays() {
        return ChronoUnit.DAYS.between(startDate, endDate) + 1;
    }

    @Override
    public String toString() {
        return String.format("Bérlés [UID: %d, Séf: %s, Konyha: %s, Időtartam: %s - %s, Teljes díj: %.2f EUR]",
                uid, name, cuisine, startDate, endDate, getTotalPrice());
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public void setChefId(int chefId) {
        this.chefId = chefId;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setDailyRate(double dailyRate) {
        this.dailyRate = dailyRate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCuisine(String cuisine) {
        this.cuisine = cuisine;
    }
}