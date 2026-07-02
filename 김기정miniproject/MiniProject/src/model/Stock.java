package model;

public class Stock {


    private String stockName;     // 종목명
    private int buyPrice;         // 매수가
    private int quantity;         // 수량
    private String buyDate;       // 매수일
    private String memo;          // 매수 이유
    private int currentPrice;     // 현재가



    public Stock(String stockName,
                 int buyPrice,
                 int quantity,
                 String buyDate,
                 String memo,
                 int currentPrice) {

        this.stockName = stockName;
        this.buyPrice = buyPrice;
        this.quantity = quantity;
        this.buyDate = buyDate;
        this.memo = memo;
        this.currentPrice = currentPrice;

    }


    public String getStockName() {
        return stockName;
    }

    public int getBuyPrice() {
        return buyPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getBuyDate() {
        return buyDate;
    }

    public String getMemo() {
        return memo;
    }

    public int getCurrentPrice() {
        return currentPrice;
    }



    public void setStockName(String stockName) {
        this.stockName = stockName;
    }

    public void setBuyPrice(int buyPrice) {
        this.buyPrice = buyPrice;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setBuyDate(String buyDate) {
        this.buyDate = buyDate;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public void setCurrentPrice(int currentPrice) {
        this.currentPrice = currentPrice;
    }


    public double getProfitRate() {

        return (double)(currentPrice - buyPrice) / buyPrice * 100;

    }


    public String toString() {

        return "종목명 : " + stockName
                + "\n매수가 : " + buyPrice
                + "\n수량 : " + quantity
                + "\n매수일 : " + buyDate
                + "\n매수이유 : " + memo
                + "\n현재가 : " + currentPrice
                + "\n수익률 : "
                + String.format("%.2f", getProfitRate()) + "%";

    }

}