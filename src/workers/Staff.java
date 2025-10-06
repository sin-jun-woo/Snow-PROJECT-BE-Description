package workers; // 이 클래스가 'workers' 패키지에 속해 있음을 선언합니다.

import customers.Customer; // 'customers' 패키지에서 Customer 클래스를 가져옵니다.
import enums.ServiceType; // 'enums' 패키지에서 ServiceType 열거형을 가져옵니다.
import infos.SaleInfo; // 'infos' 패키지에서 SaleInfo 클래스를 가져옵니다.
import sneakers.SneakerPackageInfo; // 'sneakers' 패키지에서 SneakerPackageInfo 클래스를 가져옵니다.
import sneakers.Sneakers; // 'sneakers' 패키지에서 Sneakers 클래스를 가져옵니다.
import sneakers.SneakersInfo; // 'sneakers' 패키지에서 SneakersInfo 클래스를 가져옵니다.

import java.io.*; // 파일 입출력(I/O) 관련 클래스들을 가져옵니다.
import java.util.*; // 자바 유틸리티 클래스들(Map, List, Optional 등)을 가져옵니다.

// 매장 직원의 역할을 정의하는 Staff 클래스입니다.
public class Staff {
    // 운동화 모델 이름을 키(String)로, 운동화 상세 정보(SneakersInfo)를 값으로 가지는 맵입니다.
    private Map<String, SneakersInfo> sneakersInfoMap;
    // 운동화 모델 이름을 키(String)로, 재고 수량(Long)을 값으로 가지는 맵입니다.
    private Map<String, Long> sneakersStockMap;
    // 판매 기록(SaleInfo)을 저장하는 리스트입니다.
    private List<SaleInfo> saleInfoList;
    // 총 매출액을 저장하는 변수입니다.
    private long salesAmount;

    // Staff 객체를 생성할 때 호출되는 생성자입니다.
    public Staff(long salesAmount) {
        // 필드 변수들을 초기화합니다.
        this.sneakersInfoMap = new HashMap<>(); // 운동화 정보 맵을 새로 생성합니다.
        this.sneakersStockMap = new HashMap<>(); // 운동화 재고 맵을 새로 생성합니다.
        this.saleInfoList = new ArrayList<>(); // 판매 기록 리스트를 새로 생성합니다.
        this.salesAmount = salesAmount; // 초기 매출액을 파라미터로 받은 값으로 설정합니다.
    }

    // 'nike-sneaker-characters.txt' 파일을 읽어 운동화 정보를 초기화하는 메소드입니다.
    public void readFileAndSetSneakerInfoMap() {
        // try-with-resources 구문을 사용하여 파일 리소스를 안전하게 관리합니다.
        try (BufferedReader fis = new BufferedReader(new FileReader("src/nike-sneaker-characters.txt"))) {

            String line; // 파일에서 한 줄씩 읽어올 문자열 변수입니다.
            while (true) { // 파일의 끝까지 무한 반복합니다.
                line = fis.readLine(); // 파일에서 한 줄을 읽습니다.
                if (line == null) break; // 파일의 끝에 도달하면(읽을 내용이 없으면) 반복을 중단합니다.

                String[] strArray = line.split("\\|"); // 읽어온 줄을 "|" 문자를 기준으로 나눕니다.
                String modelName = strArray[0]; // 첫 번째 부분은 모델 이름입니다.
                long price = Long.parseLong(strArray[1]); // 두 번째 부분은 가격이며, long 타입으로 변환합니다.
                String[] features = strArray[2].split(","); // 세 번째 부분은 특징들이며, ","를 기준으로 나눕니다.

                // 읽어온 정보로 SneakersInfo 객체를 생성합니다.
                SneakersInfo sneakersInfo = new SneakersInfo(modelName, price, features);
                // 모델 이름을 키로 하여 운동화 정보 맵에 저장합니다.
                sneakersInfoMap.put(modelName, sneakersInfo);
            }
        } catch (IOException e) { // 파일 입출력 중 예외가 발생하면 처리합니다.
            e.printStackTrace(); // 예외 발생 내역을 콘솔에 출력합니다.
        }
        // 정보 숙지가 완료되었음을 알리는 메시지를 출력합니다.
        System.out.println("직원: 운동화 정보 다음과 같이 숙지하였습니다. " + this.sneakersInfoMap);
    }

    // 'nike-sneaker-stocks.txt' 파일을 읽어 운동화 재고를 초기화하는 메소드입니다.
    public void readFileAndSetSneakersStockMap() {
        try (BufferedReader fis = new BufferedReader(new FileReader("src/nike-sneaker-stocks.txt"))) {

            String line;
            while (true) {
                line = fis.readLine();
                if (line == null) break;

                String[] strArray = line.split("\\|"); // "|" 문자를 기준으로 문자열을 나눕니다.
                String modelName = strArray[0]; // 첫 번째 부분은 모델 이름입니다.
                long stock = Long.parseLong(strArray[1]); // 두 번째 부분은 재고 수량이며, long 타입으로 변환합니다.

                // 모델 이름을 키로 하여 재고 맵에 저장합니다.
                sneakersStockMap.put(modelName, stock);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        // 재고 숙지가 완료되었음을 알리는 메시지를 출력합니다.
        System.out.println("직원: 운동화 재고 정보 다음과 같이 숙지하였습니다. " + this.sneakersStockMap);
    }

    // 고객에게 특정 운동화 모델의 정보를 안내하는 메소드입니다.
    public void answerNikeSneakerInfo(String sneakerModel) {
        // 맵에서 모델 이름으로 정보를 찾고, 없으면 예외를 발생시킵니다.
        SneakersInfo sneakersInfo = Optional.ofNullable(sneakersInfoMap.getOrDefault(sneakerModel, null))
                .orElseThrow(() -> new RuntimeException("해당 Sneaker 모델이 없습니다."));
        // 찾은 정보를 바탕으로 고객에게 설명하는 메시지를 출력합니다.
        System.out.println("직원: 이  " + sneakerModel + " 운동화는" + sneakersInfo.getFeature() + " 의 특징들과 " + sneakersInfo.getPrice() + "의 가격을 가지고 있습니다");
    }

    // 특정 운동화 모델의 가격을 반환하는 메소드입니다.
    public long answerNikeSneakerPrice(String sneakerModel) {
        // 맵에서 모델 이름으로 정보를 찾고, 없으면 예외를 발생시킵니다.
        SneakersInfo sneakersInfo = Optional.ofNullable(sneakersInfoMap.getOrDefault(sneakerModel, null))
                .orElseThrow(() -> new RuntimeException("해당 Sneaker 모델이 없습니다."));
        // 찾은 정보에서 가격을 반환합니다.
        return sneakersInfo.getPrice();
    }

    // 특정 모델의 재고가 있는지 확인하는 메소드입니다.
    public boolean checkHavingNikeSneakersInStore(String modelName) {
        long stock = sneakersStockMap.get(modelName); // 모델 이름으로 재고를 조회합니다.
        return stock >= 1; // 재고가 1개 이상이면 true, 아니면 false를 반환합니다.
    }

    // 결제를 안내하는 메시지를 출력하는 메소드입니다.
    public void sayPayment(String modelName) {
        // 맵에서 모델 이름으로 정보를 찾고, 없으면 예외를 발생시킵니다.
        SneakersInfo sneakersInfo = Optional.ofNullable(sneakersInfoMap.getOrDefault(modelName, null))
                .orElseThrow(() -> new RuntimeException("해당 Sneaker 모델이 없습니다."));
        // 주문 및 가격 안내 메시지를 형식에 맞춰 출력합니다.
        System.out.printf("직원: 고객님 %s 주문 도와드리겠습니다. 가격은 %d 입니다.\n", modelName, sneakersInfo.getPrice());

    }

    // 받은 현금을 매출액에 더하는 메소드입니다.
    public void addSalesAmount(long cache) {
        System.out.printf("직원: 현금 %d 확인하였습니다.\n", cache); // 받은 현금을 확인하는 메시지를 출력합니다.
        this.salesAmount += cache; // 총 매출액에 받은 현금을 더합니다.
    }

    // 판매 정보를 기록하는 메소드입니다.
    public void recordMysaleInfo(ServiceType serviceType, Customer customer, long cache) {
        // 판매 정보를 담는 SaleInfo 객체를 생성합니다.
        SaleInfo saleInfo = new SaleInfo(serviceType, customer, cache);
        // 생성된 판매 정보를 리스트에 추가합니다.
        saleInfoList.add(saleInfo);
    }

    // 고객에게 운동화를 제공하는 메소드입니다. (판매 처리)
    public Sneakers offerNikeSneakers(String modelName) {
        // 맵에서 모델 이름으로 정보를 찾고, 없으면 예외를 발생시킵니다.
        SneakersInfo sneakersInfo = Optional.ofNullable(sneakersInfoMap.getOrDefault(modelName, null))
                .orElseThrow(() -> new RuntimeException("해당 Sneaker 모델이 없습니다."));

        // 재고를 1 감소시킵니다.
        long existedStock = sneakersStockMap.get(modelName); // 현재 재고를 가져옵니다.
        sneakersStockMap.put(modelName, existedStock - 1); // 재고를 1 줄여서 다시 맵에 저장합니다.

        // 판매된 운동화 객체를 생성하여 반환합니다.
        return new Sneakers(sneakersInfo);
    }

    // 배송 관리자에게 운동화 포장을 요청하는 메소드입니다.
    public SneakerPackageInfo orderNikeSneakersToDeliverManager(String modelName, DeliveryManager deliveryManager) {
        // 배송 관리자에게 모델 이름을 전달하고 포장 정보를 받아 반환합니다.
        return deliveryManager.askPackageSneaker(modelName);
    }

    // 고객에게 배송 정보를 안내하는 메소드입니다.
    public void saySneakerPackageInfo(SneakerPackageInfo sneakerPackageInfo) {
        // 배송 시간과 비용 정보를 형식에 맞춰 출력합니다.
        System.out.printf("직원: 고객님 배송은 %d 시간 걸릴 예정이고, 배송 금액은 %d 소요되십니다.\n", sneakerPackageInfo.getHoursForDeliver(), sneakerPackageInfo.getCost());
    }

    // 고객에게 환불을 처리해주는 메소드입니다.
    public long returnRefund(Customer customer) {
        String modelName = customer.getSneakerModel(); // 고객이 가진 운동화 모델을 가져옵니다.
        SneakersInfo sneakersInfo = sneakersInfoMap.get(modelName); // 해당 모델의 정보를 가져옵니다.

        long price = customer.calculateNikePrice(sneakersInfo.getPrice()); // 고객 등급에 따른 환불액을 계산합니다.
        long stock = this.sneakersStockMap.get(modelName); // 현재 재고를 가져옵니다.

        this.salesAmount -= price; // 총 매출액에서 환불액을 뺍니다.
        this.sneakersStockMap.put(modelName, stock + 1); // 재고를 1 늘립니다.

        return price; // 환불해 줄 금액을 반환합니다.
    }

    // 포장된 운동화 정보를 제공하는 메소드입니다.
    public SneakersInfo giveSneakerPackage(String modelName) {
        // 모델 이름으로 운동화 정보를 찾아 반환합니다.
        return this.sneakersInfoMap.get(modelName);
    }

    // 오늘의 상세 판매 내역을 'staff-sales.txt.txt' 파일에 기록하는 메소드입니다.
    public void writeTodaySalesClip() {
        String filename = "src/staff-sales.txt.txt"; // 출력할 파일 이름입니다.

        try (PrintWriter printWriter = new PrintWriter(new FileWriter(filename))) {
            // 판매 기록 리스트를 순회합니다.
            for (SaleInfo saleInfo : saleInfoList) {
                printWriter.println(saleInfo); // 각 판매 정보를 파일에 한 줄씩 씁니다.
            }
        } catch (IOException e) {
            System.out.println("파일을 쓰는 도중 오류가 발생했습니다: " + e.getMessage());
        }

    }

    // 오늘의 총 매출을 'today-sales.txt' 파일에 기록하는 메소드입니다.
    public void writeTodaySales() {
        String filename = "src/today-sales.txt";

        try (PrintWriter printWriter = new PrintWriter(new FileWriter(filename))) {
            // "staff|매출액" 형식으로 파일에 씁니다.
            printWriter.println("staff" + "|" + salesAmount);
        } catch (IOException e) {
            System.out.println("파일을 쓰는 도중 오류가 발생했습니다: " + e.getMessage());
        }
    }

    // 오늘의 최종 재고를 'nike-sneaker-stocks-2.txt' 파일에 기록하는 메소드입니다.
    public void writeTodayStocks() {
        String filename = "src/nike-sneaker-stocks-2.txt";

        try (PrintWriter printWriter = new PrintWriter(new FileWriter(filename))) {
            // 재고 맵의 모든 항목을 순회합니다.
            for (Map.Entry<String, Long> entry : sneakersStockMap.entrySet()) {
                String modelName = entry.getKey(); // 모델 이름을 가져옵니다.
                Long stocks = entry.getValue(); // 재고 수량을 가져옵니다.

                // "모델이름|재고수량" 형식으로 파일에 씁니다.
                printWriter.println(modelName + "|" + stocks);
            }

        } catch (IOException e) {
            System.out.println("파일을 쓰는 도중 오류가 발생했습니다: " + e.getMessage());
        }

    }
}
