package customers; // 이 클래스가 'customers' 패키지에 속해 있음을 선언합니다.

import enums.CustomerLevel; // 'enums' 패키지에서 CustomerLevel 열거형을 가져옵니다.

// Customer 클래스를 상속받아 VIP 고객의 특징을 정의하는 클래스입니다.
public class VIPCustomer extends Customer{
    // VIP 고객의 운동화 할인율을 0.2 (20%)로 정의합니다.
    private double sneakerDisCountRatio = 0.2;
    // VIP 고객의 배송비 할인율을 1.0 (100%, 즉 무료)로 정의합니다.
    private double deliveryDisCountRatio = 1.0;

    // VIPCustomer 객체를 생성할 때 호출되는 생성자입니다.
    // 고객 이름, 예산, 원하는 운동화 모델, 배송 선호 여부를 파라미터로 받습니다.
    public VIPCustomer(String customerName, Long cache, String sneakerModel, Boolean likeDelivery) {
        // 부모 클래스인 Customer의 생성자를 호출하여 공통적인 고객 정보를 초기화합니다.
        super(customerName, cache, sneakerModel, likeDelivery);
        // 이 클래스로 생성된 고객의 등급을 CustomerLevel.VIP로 설정합니다.
        this.customerLevel = CustomerLevel.VIP;
    }

    // 부모 클래스(Customer)의 calculateNikePrice 메소드를 재정의(Override)합니다.
    // VIP 등급에 맞는 할인율을 적용하여 최종 운동화 가격을 계산합니다.
    @Override
    public long calculateNikePrice(long nikePrice) {
        // 고객이 자신의 등급과 할인율을 인지하고 있음을 나타내는 메시지를 출력합니다.
        System.out.printf("손님: 저 %s 등급이어서 운동화 할인 %.2f 되는 걸로 알고 있습니다.\n", this.customerLevel, this.sneakerDisCountRatio);
        // 원래 가격에서 20% 할인된 금액을 계산하고, 소수점을 반올림하여 long 타입으로 반환합니다.
        return Math.round(nikePrice * (1 - sneakerDisCountRatio)); // 20% 할인
    }

    // 부모 클래스(Customer)의 calculateDeliveryCost 메소드를 재정의(Override)합니다.
    // VIP 등급에 맞는 할인율을 적용하여 최종 배송비를 계산합니다.
    @Override
    public long calculateDeliveryCost(long cost) {
        // 고객이 자신의 등급과 배송비 할인율을 인지하고 있음을 나타내는 메시지를 출력합니다.
        System.out.printf("손님: 저 %s 등급이어서 배송 할인 %.2f 되는 걸로 알고 있습니다.\n", this.customerLevel, this.deliveryDisCountRatio);
        // 원래 배송비에서 100% 할인된 금액(즉, 0원)을 계산하고, 반올림하여 long 타입으로 반환합니다.
        return Math.round(cost * (1 - deliveryDisCountRatio)); // 100% 할인
    }
}
