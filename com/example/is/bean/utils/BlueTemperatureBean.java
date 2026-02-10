package com.example.is.bean.utils;

public class BlueTemperatureBean {
    private String cardId;
    private String date;
    private String temperatureValue;

    public String getTemperatureValue() {
        return this.temperatureValue;
    }

    public void setTemperatureValue(String str) {
        this.temperatureValue = str;
    }

    public String getCardId() {
        return this.cardId;
    }

    public void setCardId(String str) {
        this.cardId = str;
    }

    public String getDate() {
        return this.date;
    }

    public void setDate(String str) {
        this.date = str;
    }
}