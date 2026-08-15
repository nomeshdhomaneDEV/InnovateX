package com.nomesh.autoassist.ModelClass;

import java.io.Serializable;

public class Provider implements Serializable {
    private Long id;
    private String name;
    private double rating;
    private double distance; // in km
    private int estimatedArrival; // in mins
    private double basePrice;
    private boolean isAvailable;

    public Provider() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }
    
    public double getDistance() { return distance; }
    public void setDistance(double distance) { this.distance = distance; }
    
    public int getEstimatedArrival() { return estimatedArrival; }
    public void setEstimatedArrival(int estimatedArrival) { this.estimatedArrival = estimatedArrival; }
    
    public double getBasePrice() { return basePrice; }
    public void setBasePrice(double basePrice) { this.basePrice = basePrice; }
    
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
}
