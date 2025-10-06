package enums; // 이 열거형(enum)이 'enums' 패키지에 속해 있음을 선언합니다.

// 서비스의 종류를 정의하는 열거형(enum)입니다.
// enum은 서로 관련 있는 상수들의 집합을 정의할 때 사용합니다.
public enum ServiceType {
    // 열거형의 각 상수를 정의합니다. 각 상수는 ServiceType의 인스턴스(객체)입니다.
    // 괄호 안의 문자열은 아래 생성자를 통해 각 상수의 serviceName 필드에 저장됩니다.
    SALE("판매"),
    DELIVERY("배송"),
    REFUND("환불"),
    DELIVERY_DONE("배송완료");

    // 각 서비스 종류의 한글 이름을 저장하기 위한 private 필드입니다.
    private String serviceName;

    // ServiceType 열거형의 생성자입니다.
    // 열거형의 생성자는 외부에서 호출할 수 없으며(private이 기본),
    // 위의 상수들이 정의될 때 내부적으로만 호출됩니다.
    ServiceType(String serviceName) {
        // 파라미터로 받은 한글 이름을 serviceName 필드에 할당합니다.
        this.serviceName = serviceName;
    }
}
