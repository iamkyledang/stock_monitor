package com.myproject;

import java.util.HashMap;
import java.util.Map;

public class StockRealtimePriceView implements StockViewer {
    private final Map<String, Double> lastPrices = new HashMap<>();

    @Override
    public void onUpdate(StockPrice stockPrice) {
        // TODO: Implement logic to check if price has changed and log it
        Double temp_price=lastPrices.get(stockPrice.getCode());        
        if(temp_price==null){
            lastPrices.put(stockPrice.getCode(),stockPrice.getAvgPrice());
            return;            
        }

        if (!temp_price.equals(stockPrice.getAvgPrice())) {
            Logger.logRealtime(stockPrice.getCode(), stockPrice.getAvgPrice());
            lastPrices.put(stockPrice.getCode(),stockPrice.getAvgPrice());
        }
    }
}
