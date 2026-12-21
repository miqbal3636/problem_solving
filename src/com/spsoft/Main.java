package com.spsoft;

import java.util.*;
import java.util.stream.*;

public class Main {

    public record StockData(String symbol, String date, double price) {}

    // Grouping stock data by date
    private static Map<String, List<StockData>> groupStockDateByDate(List<StockData> stockDataList) {
        return stockDataList.stream()
                .collect(Collectors.groupingBy(StockData::date));

    }

    public static void main(String[] args) {
        List<StockData> stockDataList = Arrays.asList(
                new StockData("AAPL", "2025-03-24", 150.25),
                new StockData("GOOGL", "2025-03-24", 2800.50),
                new StockData("AAPL", "2025-03-25", 155.75),
                new StockData("GOOGL", "2025-03-25", 2850.00),
                new StockData("MSFT", "2025-03-25", 310.00)
        );

        Map<String, List<StockData>> stockDataByDate = groupStockDateByDate(stockDataList);

        stockDataByDate.forEach((date, stocks) -> {
            System.out.println("Date: " + date);
            stocks.forEach(System.out::println);
        });

        /*
            Date: 2025-03-24
            StockData[symbol=AAPL, date=2025-03-24, price=150.25]
            StockData[symbol=GOOGL, date=2025-03-24, price=2800.5]
            Date: 2025-03-25
            StockData[symbol=AAPL, date=2025-03-25, price=155.75]
            StockData[symbol=GOOGL, date=2025-03-25, price=2850.0]
            StockData[symbol=MSFT, date=2025-03-25, price=310.0]

         */

    }


}
