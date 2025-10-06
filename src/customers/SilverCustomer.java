package customers; // 이 클래스가 'customers' 패키지에 속해 있음을 선언합니다.

import enums.CustomerLevel; // 'enums' 패키지에서 CustomerLevel 열거형을 가져옵니다.

// Customer 클래스를 상속받아 SILVER 등급 고객의 특징을 정의하는 클래스입니다.
public class SilverCustomer extends Customer {

    // SilverCustomer 객체를 생성할 때 호출되는 생성자입니다.
    // 고객 이름, 예산, 원하는 운동화 모델, 배송 선호 여부를 파라미터로 받습니다.
    public SilverCustomer(String customerName, Long cache, String sneakerModel, boolean likeDelivery) {
        // 부모 클래스인 Customer의 생성자를 호출하여 모든 고객이 공통으로 가지는
        // 이름, 예산 등의 정보를 초기화합니다.
        super(customerName, cache, sneakerModel, likeDelivery);
        
        // 이 클래스로 생성된 고객의 등급을 CustomerLevel.SILVER로 설정합니다.
        this.customerLevel = CustomerLevel.SILVER;
    }
    
    // 이 클래스는 VIPCustomer나 GoldCustomer와 달리 할인율을 적용하는 메소드(calculateNikePrice 등)를
    // 재정의(Override)하지 않았습니다.
    // 따라서 가격 계산 시 부모 클래스인 Customer에 정의된 기본 동작(할인 없음)을 그대로 따르게 됩니다.
}
