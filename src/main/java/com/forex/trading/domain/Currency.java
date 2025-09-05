package com.forex.trading.domain;

public class Currency {

    private Integer id;
    private String name;
    private String symbol;
    private Float rate;

    public Currency() {}

    public Currency(Integer id, String name, String symbol, Float rate) {
        this.id = id;
        this.name = name;
        this.symbol = symbol;
        this.rate = rate;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public Float getRate() {
        return rate;
    }

    public void setRate(Float rate) {
        this.rate = rate;
    }
}
