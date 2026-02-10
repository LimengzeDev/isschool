package com.xckj.base.bean.dbbean;

public class DBTemperature {
    private String cardId;
    private String date;
    private Long id;
    private String identifica;
    private Integer state;
    private String temperatureValue;
    private long timestamp;

    public DBTemperature(Long l, String str, String str2, String str3, Integer num, String str4, long j) {
        this.id = l;
        this.temperatureValue = str;
        this.cardId = str2;
        this.date = str3;
        this.state = num;
        this.identifica = str4;
        this.timestamp = j;
    }

    public DBTemperature(String str, String str2, String str3, Integer num, String str4, long j) {
        this.temperatureValue = str;
        this.cardId = str2;
        this.date = str3;
        this.state = num;
        this.identifica = str4;
        this.timestamp = j;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long l) {
        this.id = l;
    }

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

    public Integer getState() {
        return this.state;
    }

    public void setState(Integer num) {
        this.state = num;
    }

    public String getIdentifica() {
        return this.identifica;
    }

    public void setIdentifica(String str) {
        this.identifica = str;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }
}