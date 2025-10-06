package workers; // 이 클래스가 'workers' 패키지에 속해 있음을 선언합니다.

import customers.Customer; // 'customers' 패키지에서 Customer 클래스를 가져옵니다.
import enums.ServiceType; // 'enums' 패키지에서 ServiceType 열거형을 가져옵니다.
import infos.DeliveryInfo; // 'infos' 패키지에서 DeliveryInfo 클래스를 가져옵니다.
import sneakers.SneakerPackageInfo; // 'sneakers' 패키지에서 SneakerPackageInfo 클래스를 가져옵니다.
import sneakers.Sneakers; // 'sneakers' 패키지에서 Sneakers 클래스를 가져옵니다.
import sneakers.SneakersInfo; // 'sneakers' 패키지에서 SneakersInfo 클래스를 가져옵니다.
import sneakers.SneakersPackage; // 'sneakers' 패키지에서 SneakersPackage 클래스를 가져옵니다.

import java.io.*; // 파일 입출력(I/O) 관련 클래스들을 가져옵니다.
import java.util.ArrayList; // ArrayList 클래스를 가져옵니다.
import java.util.HashMap; // HashMap 클래스를 가져옵니다.
import java.util.List; // List 인터페이스를 가져옵니다.
import java.util.Map; // Map 인터페이스를 가져옵니다.

// 배송 관리자의 역할을 정의하는 DeliveryManager 클래스입니다.
public class DeliveryManager {
    private long salesAmount; // 배송으로 발생한 총 매출액을 저장하는 변수입니다.
    // 운동화 모델 이름을 키(String)로, 운동화 배송 정보(SneakerPackageInfo)를 값으로 가지는 맵입니다.
    private Map<String, SneakerPackageInfo> sneakerPackageInfoMap;

    // 배송 기록(DeliveryInfo)을 저장하는 리스트입니다.
    private List<DeliveryInfo> deliveries;

    // DeliveryManager 객체를 생성할 때 호출되는 생성자입니다.
    public DeliveryManager(long salesAmount) {
        this.salesAmount = salesAmount; // 초기 매출액을 파라미터로 받은 값으로 설정합니다.
        this.sneakerPackageInfoMap = new HashMap<>(); // 운동화 배송 정보 맵을 새로 생성합니다.
        this.deliveries = new ArrayList<>(); // 배송 기록 리스트를 새로 생성합니다.
    }

    // 'nike-sneaker-delivery-infos.txt' 파일을 읽어 배송 정보를 초기화하는 메소드입니다.
    public void readFileAndSetSneakersDeliveryMap() {
        // try-with-resources 구문을 사용하여 파일 리소스를 안전하게 관리합니다.
        try(BufferedReader fis = new BufferedReader(new FileReader("src/nike-sneaker-delivery-infos.txt"))){

            String line; // 파일에서 한 줄씩 읽어올 문자열 변수입니다.
            while(true){ // 파일의 끝까지 무한 반복합니다.
                line = fis.readLine(); // 파일에서 한 줄을 읽습니다.
                if(line == null) break; // 파일의 끝에 도달하면(읽을 내용이 없으면) 반복을 중단합니다.

                // 읽어온 줄을 "|" 문자를 기준으로 나눕니다. 자바에서 |는 특수문자이므로 \\로 이스케이프 처리합니다.
                String[] strArray = line.split("\\|");
                String modelName = strArray[0]; // 첫 번째 부분은 모델 이름입니다.
                long hours = Long.parseLong(strArray[1]); // 두 번째 부분은 배송 소요 시간이며, long 타입으로 변환합니다.
                long cost = Long.parseLong(strArray[2]); // 세 번째 부분은 배송 비용이며, long 타입으로 변환합니다.

                // 읽어온 정보로 SneakerPackageInfo 객체를 생성합니다.
                SneakerPackageInfo sneakerPackageInfo = new SneakerPackageInfo(modelName,hours,cost);
                // 모델 이름을 키로 하여 배송 정보 맵에 저장합니다.
                sneakerPackageInfoMap.put(modelName, sneakerPackageInfo);
            }
        } catch (IOException e) { // 파일 입출력 중 예외가 발생하면 처리합니다.
            e.printStackTrace(); // 예외 발생 내역을 콘솔에 출력합니다.
        }
        // 배송 정보 숙지가 완료되었음을 알리는 메시지를 출력합니다.
        System.out.println("배송 담당자: 운동화 배송 정보 다음과 같이 숙지하였습니다. " + this.sneakerPackageInfoMap);
    }

    // 직원의 포장 요청에 대해 해당 모델의 배송 정보를 반환하는 메소드입니다.
    public SneakerPackageInfo askPackageSneaker(String modelName) {
        // 맵에서 모델 이름으로 배송 정보를 찾아 반환합니다.
        return sneakerPackageInfoMap.get(modelName);
    }

    // 운동화 포장 객체를 생성하는 메소드입니다.
    public SneakersPackage makeSneakerPackage(String modelName, Staff staff) {
        System.out.println("배송 담당자: Sneaker 배송 완료되었습니다.");

        // 직원(Staff) 객체를 통해 해당 모델의 운동화 정보를 가져옵니다.
        SneakersInfo sneakersInfo = staff.giveSneakerPackage(modelName);

        // 가져온 정보로 실제 운동화(Sneakers) 객체를 생성합니다.
        Sneakers nikeSneakers = new Sneakers(sneakersInfo);
        // 비어있는 운동화 포장(SneakersPackage) 객체를 생성합니다.
        SneakersPackage sneakerPackage = new SneakersPackage();
        // 포장 객체 안에 실제 운동화 객체를 넣습니다.
        sneakerPackage.setSneakers(nikeSneakers);

        // 운동화가 담긴 포장 객체를 반환합니다.
        return sneakerPackage;
    }

    // 받은 현금(배송비)을 매출액에 더하는 메소드입니다.
    public void addSalesAmount(long cache) {
        System.out.printf("배송매니저: 현금 %d 확인하였습니다.\n", cache); // 받은 현금을 확인하는 메시지를 출력합니다.
        this.salesAmount += cache; // 총 매출액에 받은 현금을 더합니다.
    }

    // 고객에게 배송비 결제를 안내하는 메소드입니다.
    public void sayPayment(long deliveryCost) {
        System.out.printf("배송 담당자: 고객님 배송 결제 도와드리겠습니다. %d 입니다.\n", deliveryCost);
    }

    // 배송 완료 정보를 기록하는 메소드입니다.
    public void recordMyDeliveryInfo(ServiceType deliveryDone, Customer customer, long cacheDelivery) {
        // 배송 정보를 담는 DeliveryInfo 객체를 생성합니다.
        DeliveryInfo deliveryInfo = new DeliveryInfo(deliveryDone, customer, cacheDelivery);
        // 생성된 배송 정보를 리스트에 추가합니다.
        deliveries.add(deliveryInfo);
    }

    // 오늘의 상세 배송 내역을 'delivery-manager-record.txt' 파일에 기록하는 메소드입니다.
    public void writeTodayDeliveryClip() {
        String filename = "src/delivery-manager-record.txt"; // 출력할 파일 이름입니다.

        try (PrintWriter printWriter = new PrintWriter(new FileWriter(filename))) {
            // 배송 기록 리스트를 순회합니다.
            for(DeliveryInfo deliveryInfo: deliveries){
                printWriter.println(deliveryInfo); // 각 배송 정보를 파일에 한 줄씩 씁니다.
            }
        } catch (IOException e) {
            System.out.println("파일을 쓰는 도중 오류가 발생했습니다: " + e.getMessage());
        }

    }

    // 오늘의 총 배송 매출을 'today-sales.txt' 파일에 기록하는 메소드입니다.
    public void writeTodaySales() {
        String filename = "src/today-sales.txt"; // 출력할 파일 이름입니다.

        // try-with-resources 구문을 사용하며, FileWriter의 두 번째 인자로 true를 주어 파일 내용을 덧붙입니다(append).
        try (PrintWriter printWriter = new PrintWriter(new FileWriter(filename, true))) {
            // "delivery-manager|매출액" 형식으로 파일에 씁니다.
            printWriter.println("delivery-manager" + "|" + salesAmount);
        } catch (IOException e) {
            System.out.println("파일을 쓰는 도중 오류가 발생했습니다: " + e.getMessage());
        }
    }
}
