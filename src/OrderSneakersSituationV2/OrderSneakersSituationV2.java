package OrderSneakersSituationV2; // 이 클래스가 'OrderSneakersSituationV2' 패키지에 속해 있음을 선언합니다.

import customers.Customer; // 'customers' 패키지에서 Customer 클래스를 가져옵니다.
import customers.GoldCustomer; // 'customers' 패키지에서 GoldCustomer 클래스를 가져옵니다.
import customers.SilverCustomer; // 'customers' 패키지에서 SilverCustomer 클래스를 가져옵니다.
import customers.VIPCustomer; // 'customers' 패키지에서 VIPCustomer 클래스를 가져옵니다.
import enums.CustomerLevel; // 'enums' 패키지에서 CustomerLevel 열거형을 가져옵니다.
import enums.ServiceType; // 'enums' 패키지에서 ServiceType 열거형을 가져옵니다.
import sneakers.SneakerPackageInfo; // 'sneakers' 패키지에서 SneakerPackageInfo 클래스를 가져옵니다.
import sneakers.Sneakers; // 'sneakers' 패키지에서 Sneakers 클래스를 가져옵니다.
import sneakers.SneakersPackage; // 'sneakers' 패키지에서 SneakersPackage 클래스를 가져옵니다.
import workers.DeliveryManager; // 'workers' 패키지에서 DeliveryManager 클래스를 가져옵니다.
import workers.Staff; // 'workers' 패키지에서 Staff 클래스를 가져옵니다.

import java.util.ArrayList; // ArrayList 클래스를 가져옵니다.
import java.util.List; // List 인터페이스를 가져옵니다.
import java.util.Scanner; // 사용자 입력을 받기 위한 Scanner 클래스를 가져옵니다.

// 운동화 주문 상황을 시뮬레이션하는 메인 클래스입니다.
public class OrderSneakersSituationV2 {
    // 프로그램의 시작점인 main 메소드입니다.
    public static void main(String[] args){

        // 콘솔로부터 사용자 입력을 받기 위한 Scanner 객체를 생성합니다.
        Scanner scanner = new Scanner(System.in);

        // 오늘의 시작 매출액을 0으로 설정하는 상수입니다.
        final long TODAY_START_SALES_AMOUNT = 0;

        // 직원(Staff)과 배송관리자(DeliveryManager) 객체를 생성하고 초기 매출액을 0으로 설정합니다.
        Staff staff = new Staff(TODAY_START_SALES_AMOUNT);
        DeliveryManager deliveryManager = new DeliveryManager(TODAY_START_SALES_AMOUNT);
        // 고객들을 저장할 리스트를 생성합니다.
        List<Customer> customers = new ArrayList<>();

        // 직원이 파일에서 운동화 정보와 재고 정보를 읽어와 내부 데이터로 설정합니다.
        staff.readFileAndSetSneakerInfoMap();
        staff.readFileAndSetSneakersStockMap();

        // 배송관리자가 파일에서 배송 정보를 읽어와 내부 데이터로 설정합니다.
        deliveryManager.readFileAndSetSneakersDeliveryMap();

        // 고객 대기 등록을 받기 시작합니다.
        System.out.println("안녕하세요~, \"고객등급,이름,배송선호 여부,예산,운동화 모델명\" 입력해주세요");

        // 사용자가 계속 입력하는 동안 반복합니다.
        while (scanner.hasNext()){
            // 사용자가 입력한 한 줄을 읽어옵니다.
            String response = scanner.nextLine();

            // 사용자가 "끝"을 입력하면 고객 등록을 마칩니다.
            if (response.equals("끝")) break;

            // 입력 처리 중 발생할 수 있는 예외를 처리하기 위한 try-catch 블록입니다.
            try {
                // 입력받은 문자열을 쉼표(,)를 기준으로 나눕니다.
                String[] responseArray = response.split(",");
                // 각 데이터를 파싱하여 변수에 저장합니다.
                CustomerLevel customerLevel = CustomerLevel.valueOf(responseArray[0]); // 고객 등급
                String customerName = responseArray[1]; // 고객 이름
                boolean isCustomerLikeDelivery = Boolean.parseBoolean(responseArray[2]); // 배송 선호 여부
                Long cache = Long.parseLong(responseArray[3]); // 예산
                String sneakerModelName = responseArray[4]; // 원하는 운동화 모델명

                Customer customer = null; // Customer 객체를 담을 변수를 초기화합니다.
                // 고객 등급에 따라 해당하는 Customer 자식 클래스의 객체를 생성합니다.
                switch (customerLevel){
                    case VIP:
                        customer = new VIPCustomer(customerName, cache, sneakerModelName, isCustomerLikeDelivery);
                        break;
                    case GOLD:
                        customer = new GoldCustomer(customerName, cache, sneakerModelName, isCustomerLikeDelivery);
                        break;
                    case SILVER:
                        customer = new SilverCustomer(customerName, cache, sneakerModelName, isCustomerLikeDelivery);
                        break;
                }
                // 생성된 고객 객체를 대기 리스트에 추가합니다.
                customers.add(customer);
            } catch (Exception e){
                // 입력 형식이 잘못되었을 경우, 에러 메시지를 출력하고 다음 입력으로 넘어갑니다.
                e.printStackTrace();
                System.out.println("입력 형식이 잘못 되어 고객 등록 넘어갑니다.");
            }
        }
        // 고객 등록이 완료되었음을 알리고, 등록된 고객 리스트를 출력합니다.
        System.out.println("고객 대기 리스트 등록 완료되었습니다. " + customers);

        // 등록된 고객들을 한 명씩 순서대로 응대합니다.
        for(Customer customer: customers){
            try {
                // 1. 고객이 직원에게 운동화 정보를 물어봅니다.
                customer.askNikeSneakerToStaff(staff);
                // 2. 고객이 직원에게 가격을 물어보고, 등급에 따른 할인가를 확인합니다.
                long nikePrice = customer.askAndGetSneakerPriceFromStaff(staff);
                String modelName = customer.getSneakerModel();
                // 3. 고객이 가진 예산으로 운동화를 살 수 있는지 확인합니다.
                if ( !customer.isAffordable(nikePrice) ) {
                    customer.sayBye(); // 살 수 없으면 인사하고 떠납니다.
                    continue; // 다음 고객으로 넘어갑니다.
                }

                // 4. 매장에 재고가 있는지 확인합니다.
                if ( staff.checkHavingNikeSneakersInStore(modelName)){
                    // [시나리오 1: 매장 구매]
                    customer.sayOrder(); // 주문 의사를 밝힙니다.
                    staff.sayPayment(modelName); // 직원이 결제를 요청합니다.
                    long cache = customer.makePayment(nikePrice); // 고객이 결제합니다.
                    staff.addSalesAmount(cache); // 직원이 매출을 기록합니다.
                    staff.recordMysaleInfo(ServiceType.SALE, customer, cache); // 직원이 판매 내역을 기록합니다.

                    Sneakers nikeSneakers = staff.offerNikeSneakers(modelName); // 직원이 운동화를 건네줍니다.
                    customer.wearSneakers(nikeSneakers); // 고객이 운동화를 받습니다.
                    continue; // 다음 고객으로 넘어갑니다.
                }
                // 5. 재고가 없는 경우
                System.out.println("직원: 이런.. 매장에 재고가 없네요, 배송으로 안내 드리겠습니다.");

                // 6. 고객이 배송을 원하는지 확인합니다.
                if ( !customer.isLikeDelivery() ) {
                    customer.sayBye(); // 원하지 않으면 인사하고 떠납니다.
                    continue; // 다음 고객으로 넘어갑니다.
                }

                // [시나리오 2: 배송 주문]
                customer.sayOrder(); // 주문 의사를 밝힙니다.
                staff.sayPayment(modelName); // 직원이 상품 가격 결제를 요청합니다.
                long cache = customer.makePayment(nikePrice); // 고객이 상품 가격을 결제합니다.
                staff.addSalesAmount(cache); // 직원이 매출을 기록합니다.
                staff.recordMysaleInfo(ServiceType.DELIVERY, customer, cache); // 직원이 배송 판매 내역을 기록합니다.

                // 7. 직원이 배송관리자에게 배송 정보를 요청하고 고객에게 안내합니다.
                SneakerPackageInfo sneakerPackageInfo = staff.orderNikeSneakersToDeliverManager(modelName, deliveryManager);
                staff.saySneakerPackageInfo(sneakerPackageInfo);
                long estimatedCost = customer.calculateDeliveryCost(sneakerPackageInfo.getCost()); // 고객 등급에 따른 예상 배송비를 계산합니다.
                System.out.println("직원: 현재 예상 배송료는 " + estimatedCost + " 입니다.");

                // 8. 고객이 배송비를 지불할 수 있는지 확인합니다.
                if ( !customer.isAffordable(estimatedCost)){
                    // [시나리오 3: 배송비 부족으로 환불]
                    customer.requireRefund(modelName); // 환불을 요청합니다.
                    long refundCache = staff.returnRefund(customer); // 직원이 환불 처리합니다.
                    customer.getRefund(refundCache); // 고객이 환불금을 받습니다.
                    staff.recordMysaleInfo(ServiceType.REFUND, customer, refundCache); // 직원이 환불 내역을 기록합니다.
                    customer.sayBye(); // 고객이 인사하고 떠납니다.
                    continue; // 다음 고객으로 넘어갑니다.
                }

                // 9. 배송비를 지불하고 배송 절차를 진행합니다.
                customer.sayOrder(); // 배송 주문을 확정합니다.
                long deliveryCost = customer.makeDeliveryPayment(sneakerPackageInfo.getCost()); // 고객이 배송비를 결제합니다.
                SneakersPackage sneakerPackage = deliveryManager.makeSneakerPackage(modelName, staff); // 배송관리자가 상품을 포장합니다.
                deliveryManager.sayPayment(deliveryCost); // 배송관리자가 결제를 요청합니다.

                deliveryManager.addSalesAmount(deliveryCost); // 배송관리자가 매출을 기록합니다.
                deliveryManager.recordMyDeliveryInfo(ServiceType.DELIVERY_DONE, customer, deliveryCost); // 배송관리자가 배송 내역을 기록합니다.

                customer.wearSneakers(sneakerPackage.beUnBoxed()); // 고객이 배송받은 상품을 받습니다(시뮬레이션).

            } catch (Exception e){
                // 특정 고객의 처리 과정에서 문제가 발생해도 프로그램을 중단하지 않고 다음 고객으로 넘어갑니다.
                e.printStackTrace();
                System.out.println("특정 고객 진행 사항에 문제 있었지만 넘어갑니다.");
            }
        }

        // 하루 업무가 끝나고 파일에 기록을 남깁니다.
        // 오늘의 상세 판매/배송 내역을 파일에 씁니다.
        staff.writeTodaySalesClip();
        deliveryManager.writeTodayDeliveryClip();
        // 오늘의 총 매출을 파일에 씁니다.
        staff.writeTodaySales();
        deliveryManager.writeTodaySales();

        // 최종 재고 상태를 파일에 씁니다.
        staff.writeTodayStocks();
    }
}
