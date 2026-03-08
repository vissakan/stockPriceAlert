package com.justin.project.dto;

public class PriceAlert {
    private String stockSymbol;
    private double targetPrice;
    private String message;
    private String email;

    public PriceAlert() {}

    public PriceAlert(String stockSymbol, double targetPrice, String message) {
        this.stockSymbol = stockSymbol;
        this.targetPrice = targetPrice;
        this.message = message;
    }

    public String getStockSymbol() {
        return stockSymbol;
    }

    public void setStockSymbol(String stockSymbol) {
        this.stockSymbol = stockSymbol;
    }

    public double getTargetPrice() {
        return targetPrice;
    }

    public void setTargetPrice(double targetPrice) {
        this.targetPrice = targetPrice;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
    
    public String getEmail()
    {
    	return email;
    }
    
    public void setEmail(String email)
    {
    	this.email = email;
    }

    @Override
    public String toString() {
        return "Alert: " + stockSymbol + " @ " + targetPrice + " → " + message + " (Email: " + email + ")";
    }

}
