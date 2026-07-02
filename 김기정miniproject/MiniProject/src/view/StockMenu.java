package view;

import java.util.ArrayList;
import java.util.Scanner;

import controller.StockController;
import model.Stock;

public class StockMenu {

    private Scanner sc = new Scanner(System.in);
    private StockController controller = new StockController();

    // 메인 메뉴
    public void mainMenu() {

    	
        while (true) {
        	

            System.out.println("\n===== 주식 관리 프로그램 =====");
            System.out.println("1. 주식 등록");
            System.out.println("2. 전체 조회");
            System.out.println("3. 주식 수정");
            System.out.println("4. 종목 검색");
            System.out.println("5. 종목 삭제");
            System.out.println("6. 파일 저장");
            System.out.println("7. 파일 불러오기");
            System.out.println("9. 종료");
            System.out.print("번호 입력 : ");

            int menu = sc.nextInt();
            sc.nextLine();

            switch (menu) {

            case 1:
                insertStock();
                break;

            case 2:
                selectAll();
                break;

            case 3:
                updateStock();
                break;

            case 4:
                searchStock();
                break;

            case 5:
                deleteStock();
                break;
                
            case 6:
                saveFile();
                break;

            case 7:
                loadFile();
                break;

            case 9:
                System.out.println("프로그램을 종료합니다.");
                return;

                
            default:
                System.out.println("잘못 입력했습니다.");

            }

        }

    }

    // 주식 등록
    public void insertStock() {

        System.out.print("종목명 : ");
        String stockName = sc.nextLine();

        System.out.print("매수가 : ");
        int buyPrice = sc.nextInt();

        System.out.print("수량 : ");
        int quantity = sc.nextInt();
        sc.nextLine();

        System.out.print("매수일 : ");
        String buyDate = sc.nextLine();

        System.out.print("매수 이유 : ");
        String memo = sc.nextLine();

        System.out.print("현재가 : ");
        int currentPrice = sc.nextInt();
        sc.nextLine();

        Stock stock = new Stock(
                stockName,
                buyPrice,
                quantity,
                buyDate,
                memo,
                currentPrice);

        controller.insertStock(stock);

        System.out.println("등록 완료!");

    }

    // 전체 조회
    public void selectAll() {

        ArrayList<Stock> list = controller.selectAll();

        if (list.size() == 0) {

            System.out.println("등록된 종목이 없습니다.");
            return;

        }

        for (int i = 0; i < list.size(); i++) {

            System.out.println("------------------------");
            System.out.println(list.get(i));
            System.out.println("------------------------");

        }

    }

    // 주식 수정
    public void updateStock() {

        System.out.print("수정할 종목명 : ");
        String stockName = sc.nextLine();

        System.out.print("현재가 : ");
        int currentPrice = sc.nextInt();
        sc.nextLine();

        System.out.print("새 메모 : ");
        String memo = sc.nextLine();

        boolean result = controller.updateStock(
                stockName,
                currentPrice,
                memo);

        if (result) {

            System.out.println("수정 완료!");

        } else {

            System.out.println("해당 종목이 없습니다.");

        }

    }

    // 종목 검색
    public void searchStock() {

        System.out.print("검색할 종목명 : ");
        String stockName = sc.nextLine();

        Stock stock = controller.searchStock(stockName);

        if (stock == null) {

            System.out.println("해당 종목이 없습니다.");

        } else {

            System.out.println("------------------------");
            System.out.println(stock);
            System.out.println("------------------------");

        }

    }

    // 종목 삭제
    public void deleteStock() {

        System.out.print("삭제할 종목명 : ");
        String stockName = sc.nextLine();

        boolean result = controller.deleteStock(stockName);

        if (result) {

            System.out.println("삭제 완료!");

        } else {

            System.out.println("해당 종목이 없습니다.");

        }

    }
    
    public void saveFile() {

        controller.saveFile();

    }
    
    public void loadFile() {

        controller.loadFile();

    }

}