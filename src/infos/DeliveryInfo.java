package infos; // 이 클래스가 'infos' 패키지에 속해 있음을 선언합니다.

import customers.Customer; // 'customers' 패키지에서 Customer 클래스를 가져옵니다.
import enums.CustomerLevel; // 'enums' 패키지에서 CustomerLevel 열거형을 가져옵니다.
import enums.ServiceType; // 'enums' 패키지에서 ServiceType 열거형을 가져옵니다.

import java.time.LocalDateTime; // 날짜와 시간을 다루기 위한 LocalDateTime 클래스를 가져옵니다.
import java.time.format.DateTimeFormatter; // 날짜와 시간의 형식을 지정하기 위한 DateTimeFormatter 클래스를 가져옵니다.

// 배송 완료 기록 정보를 담는 클래스입니다.
public class DeliveryInfo {
    private ServiceType serviceType; // 서비스 종류(예: DELIVERY_DONE)를 저장하는 변수입니다.
    private String sneakModelName; // 배송된 운동화 모델명을 저장하는 변수입니다.
    private Long sneakerPrice; // 배송 비용을 저장하는 변수입니다. (변수명은 sneakerPrice이지만 실제로는 배송비를 담습니다)
    private CustomerLevel customerLevel; // 고객의 등급을 저장하는 변수입니다.
    private String customerName; // 고객의 이름을 저장하는 변수입니다.
    private LocalDateTime localDateTime; // 배송 기록이 생성된 날짜와 시간을 저장하는 변수입니다.

    // DeliveryInfo 객체를 생성할 때 호출되는 생성자입니다.
    // 서비스 종류, 고객 객체, 배송 비용을 파라미터로 받습니다.
    public DeliveryInfo(ServiceType serviceType, Customer customer, Long cache) {
        this.serviceType = serviceType; // 파라미터로 받은 서비스 종류를 필드에 할당합니다.
        this.sneakModelName = customer.getSneakerModel(); // 고객 객체에서 운동화 모델명을 가져와 필드에 할당합니다.
        this.customerName = customer.getCustomerName(); // 고객 객체에서 고객 이름을 가져와 필드에 할당합니다.
        this.customerLevel = customer.getCustomerLevel(); // 고객 객체에서 고객 등급을 가져와 필드에 할당합니다.
        this.sneakerPrice = cache; // 파라미터로 받은 배송 비용(cache)을 필드에 할당합니다.

        this.localDateTime = LocalDateTime.now(); // 객체가 생성되는 현재 시점의 날짜와 시간을 필드에 할당합니다.
    }

    // 객체의 정보를 파일에 기록하기 좋은 형식의 문자열로 변환하기 위해 toString() 메소드를 오버라이드(재정의)합니다.
    @Override
    public String toString() {
        // 각 필드의 값을 "|" 문자로 연결하여 하나의 문자열로 만듭니다.
        // 날짜와 시간은 "yyyy-MM-dd HH:mm:ss" 형식으로 변환합니다.
        return serviceType + "|" + sneakModelName + "|" + sneakerPrice + "|" + customerLevel + "|" + customerName + "|" + localDateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
}
