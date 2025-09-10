package com.myproject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StockFeeder {
    private List<Stock> stockList = new ArrayList<>();
    private Map<String, List<StockViewer>> viewers = new HashMap<>();
    private static StockFeeder instance = null;

    // TODO: Implement Singleton pattern
    private StockFeeder() {}

    public static StockFeeder getInstance() {
        // TODO: Implement Singleton logic
        if(instance==null){
            instance= new StockFeeder();
        }
        return instance;
    }

    public void addStock(Stock stock) {
        // TODO: Implement adding a stock to stockList
        if (!stockList.contains(stock)){
            stockList.add(stock);
            viewers.put(stock.getCode(),new ArrayList<>());
        }
    }

    public void registerViewer(String code, StockViewer stockViewer) {
        // TODO: Implement registration logic, including checking stock existence
        if (viewers.containsKey(code)){
            List<StockViewer> temp=viewers.get(code);
            if(temp!=null) {
                for(StockViewer viewer: temp){
                    if (viewer.getClass().equals(stockViewer.getClass())) {
                        Logger.errorRegister(code);
                        return;
                    }
                }
            }            

            viewers.get(code).add(stockViewer);
        }
        else{
            // viewers.put(code,new ArrayList<>());
            Logger.errorRegister(code);
        }
    }    

    public void unregisterViewer(String code, StockViewer stockViewer) {
        // TODO: Implement unregister logic, including error logging
        if(!viewers.containsKey((code))){
            Logger.errorUnregister(code);
        }
        else if (!viewers.get(code).contains(stockViewer)) {
            Logger.errorUnregister(code);
        }
        else{
            viewers.get(code).remove(stockViewer);
        }
    }

    public void notify(StockPrice stockPrice) {
        // TODO: Implement notifying registered viewers about price updatess        
        List<StockViewer> currentViewer=viewers.get(stockPrice.getCode());

        if(currentViewer!=null){
            for(StockViewer viewer: currentViewer){
                viewer.onUpdate(stockPrice);
            }
        }        
    }
}
