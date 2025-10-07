package com.cryptoApp.demo.entities;

public class BitCoin {

    private int id;
    private int currentPrice;
    private int marketTradeVolume;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(int currentPrice) {
        this.currentPrice = currentPrice;
    }

    public int getMarketTradeVolume() {
        return marketTradeVolume;
    }

    public void setMarketTradeVolume(int marketTradeVolume) {
        this.marketTradeVolume = marketTradeVolume;
    }

    public int getIntradayHighPrice() {
        return intradayHighPrice;
    }

    public void setIntradayHighPrice(int intradayHighPrice) {
        this.intradayHighPrice = intradayHighPrice;
    }

    public int getMarketCap() {
        return marketCap;
    }

    public void setMarketCap(int marketCap) {
        this.marketCap = marketCap;
    }

    private int intradayHighPrice;
    private int marketCap;

}
