package com.bitgoinDataGenerator.gen.entities;

public class BitCoin {

    private int currentPrice;

    public BitCoin(int currentPrice) {
        this.currentPrice = currentPrice;
    }

    public int getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(int currentPrice) {
        this.currentPrice = currentPrice;
    }


}
