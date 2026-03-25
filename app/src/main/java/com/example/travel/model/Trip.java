package com.example.travel.model;

import java.io.Serializable;

public class Trip implements Serializable {

    private int tripId;
    private int userId;
    private String tripName;
    private String origin;
    private String deviation;
    private String destination;
    private String startDate;
    private String endDate;
    private String description;
    private String review;

    public void setTripId(int tripId) {
        this.tripId = tripId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setTripName(String tripName) {
        this.tripName = tripName;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public void setDeviation(String deviation) {
        this.deviation = deviation;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setReview(String review) {
        this.review = review;
    }

    public void setFeel(String feel) {
        this.feel = feel;
    }

    public void setPhoto(byte[] photo) {
        this.photo = photo;
    }

    private String feel;
    private byte[] photo;

    public Trip(int tripId, int userId, String tripName, String origin, String deviation, String destination, String startDate, String endDate, String description, String review,String feel, byte[] photo) {
        this.tripId = tripId;
        this.userId = userId;
        this.tripName = tripName;
        this.deviation = deviation;
        this.origin = origin;
        this.destination = destination;
        this.startDate = startDate;
        this.endDate = endDate;
        this.description = description;
        this.review = review;
        this.feel = feel;
        this.photo = photo;
    }

    public int getTripId() {
        return tripId;
    }

    public int getUserId() {
        return userId;
    }

    public String getTripName() {
        return tripName;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDeviation() {
        return deviation;
    }
    public String getDestination() {
        return destination;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public String getDescription() {
        return description;
    }

    public String getReview() {
        return review;
    }

    public String getFeel() {
        return feel;
    }

    public byte[] getPhoto() {
        return photo;
    }
}
