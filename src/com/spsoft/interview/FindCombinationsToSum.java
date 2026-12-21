package com.spsoft.interview;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FindCombinationsToSum {
    private record StockData (String ticker,LocalDate date,Double open,Double close){};

    public static void main(String[] args) {
        List<StockData> listStockData = new ArrayList<>();
        try {
            List<String> readLines = Files.readAllLines(Paths.get("C:\\ProjectIntellij\\TestP2\\src\\main\\resources\\test.csv"));
            //readLines.forEach(System.out::println);
            readLines.stream().forEach(line ->{
                if(!line.startsWith("ticker")){
                    String str[] = line.split(",",-1);
                    LocalDate date = LocalDate.parse(str[1], DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                    listStockData.add(new StockData(str[0],date,Double.parseDouble(str[2]),Double.parseDouble(str[3])));
                    //System.out.println(date);
                }

                //System.out.println(str[0]+" "+str[1]+ " "+ str[2]+ ""+ str[3]);

            });

            listStockData.forEach(System.out::println);

            Collections.sort(listStockData,(a, b) -> -1 *  a.open.compareTo(b.open));

            listStockData.forEach(System.out::println);

            Map<LocalDate,List<StockData>> groupedByDate = listStockData.stream().collect(Collectors.groupingBy(StockData::date));

            System.out.println(groupedByDate);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    /*
    /**
Find all unique combinations of K numbers that add up to N using the numbers 1 to 9, each number used only once in a combination.
List all possible combinations without repeats, in any order.
        For example:
            1) K = 1, N = 3 -> [[3]]
            2) K = 2, N = 4 -> [[1,3]]  // note that [2,2] is not valid because the combination must contain a unique set of numbers
            3) K = 2, N = 9 -> [[1,8], [2,7], [3,6], [4,5]]
            4) K = 3, N = 9 -> [[1,2,6], ...]


*/

}