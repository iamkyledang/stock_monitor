package com.myproject;

import java.util.ArrayList;
import java.util.List;

public class HoseAdapter implements PriceFetcher {
    private HosePriceFetchLib hoseLib;
    private List<String> stockCodes;
 
    public HoseAdapter(HosePriceFetchLib hoseLib, List<String> stockCodes) {
        // TODO: Implement constructor
        this.hoseLib=hoseLib;
        this.stockCodes=stockCodes;
    }

    @Override
    public List<StockPrice> fetch() {
        // TODO: Fetch stock data and convert it to StockPrice list
        List<StockPrice> stockPrices= new ArrayList<>();

        List<HoseData> hosedataList= hoseLib.getPrices(stockCodes);
        for(HoseData hosedata: hosedataList){
            stockPrices.add(convertToStockPrice(hosedata));
        }
        
        return stockPrices;
        // return null;
    }

    private StockPrice convertToStockPrice(HoseData hoseData) {
        return new StockPrice(hoseData.getStockCode(), hoseData.getPrice(), hoseData.getVolume(), hoseData.getTimestamp());
        // TODO: Convert HoseData to StockPrice
        // return null;
    }
}
