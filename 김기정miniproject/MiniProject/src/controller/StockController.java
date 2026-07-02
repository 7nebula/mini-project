package controller;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import model.Stock;

public class StockController {

    // 주식 정보를 저장하는 리스트
    private ArrayList<Stock> stockList;

    // 기본 생성자
    public StockController() {

        stockList = new ArrayList<Stock>();

    }
    
    //로드 파일
    public void loadFile() {

        stockList.clear();

        try {

            BufferedReader br = new BufferedReader(
                    new FileReader("stock.txt"));

            String line;

            while((line = br.readLine()) != null) {

                String[] data = line.split(",");

                Stock stock = new Stock(
                        data[0],
                        Integer.parseInt(data[1]),
                        Integer.parseInt(data[2]),
                        data[3],
                        data[4],
                        Integer.parseInt(data[5]));

                stockList.add(stock);

            }

            br.close();

            System.out.println("파일 불러오기 완료!");

        } catch(IOException e) {

            e.printStackTrace();

        }

    }

// 정보저장
    public void saveFile() {

        try {

            BufferedWriter bw = new BufferedWriter(
                    new FileWriter("stock.txt"));

            for(int i = 0; i < stockList.size(); i++) {

                Stock s = stockList.get(i);

                bw.write(
                        s.getStockName() + ","
                        + s.getBuyPrice() + ","
                        + s.getQuantity() + ","
                        + s.getBuyDate() + ","
                        + s.getMemo() + ","
                        + s.getCurrentPrice());

                bw.newLine();

            }

            bw.close();

            System.out.println("파일 저장 완료!");

        } catch(IOException e) {

            e.printStackTrace();

        }

    }
    // 주식 등록

    public void insertStock(Stock stock) {

        stockList.add(stock);

    }

    // 전체 조회


    public ArrayList<Stock> selectAll() {

        return stockList;

    }

    // 종목 검색
    public Stock searchStock(String stockName) {

        for (int i = 0; i < stockList.size(); i++) {

            if (stockList.get(i).getStockName().equals(stockName)) {

                return stockList.get(i);

            }

        }

        return null;

    }

 
    // 주식 수정
 
    public boolean updateStock(String stockName,
                               int currentPrice,
                               String memo) {

        for (int i = 0; i < stockList.size(); i++) {

            if (stockList.get(i).getStockName().equals(stockName)) {

                stockList.get(i).setCurrentPrice(currentPrice);
                stockList.get(i).setMemo(memo);

                return true;

            }

        }

        return false;

    }


    // 주식 삭제

    public boolean deleteStock(String stockName) {

        for (int i = 0; i < stockList.size(); i++) {

            if (stockList.get(i).getStockName().equals(stockName)) {

                stockList.remove(i);

                return true;

            }

        }
        
       
        
       
        

        return false;

    }


}