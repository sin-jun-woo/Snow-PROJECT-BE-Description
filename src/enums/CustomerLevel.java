package enums; // 이 열거형(enum)이 'enums' 패키지에 속해 있음을 선언합니다.

// 고객의 등급(VIP, GOLD, SILVER)을 정의하는 열거형입니다.
public enum CustomerLevel {
    // 열거형의 각 상수를 정의합니다.
    // 괄호 안의 문자열은 아래 생성자를 통해 각 상수의 koreanName 필드에 저장됩니다.
    VIP("vip 등급 고객"),
    GOLD("gold 등급 고객"),
    SILVER("silver 등급 고객");

    // 각 등급의 한글 이름을 저장하기 위한 private final 필드입니다.
    // final 키워드는 이 필드가 생성자를 통해 한 번만 초기화될 수 있음을 의미합니다.
    private final String koreanName;

    // CustomerLevel 열거형의 생성자입니다.
    // 열거형의 생성자는 외부에서 호출할 수 없으며(private이 기본),
    // 위의 상수들이 정의될 때 내부적으로만 호출됩니다.
    CustomerLevel(String koreanName) {
        // 파라미터로 받은 한글 이름을 koreanName 필드에 할당합니다.
        this.koreanName = koreanName;
    }

    // 등급의 한글 이름을 반환하는 메소드(getter)입니다.
    public String getKoreanName() {
        return koreanName;
    }

    // 객체의 정보를 문자열로 표현하기 위해 Object 클래스의 toString() 메소드를 오버라이드(재정의)합니다.
    @Override
    public String toString() {
        // 열거형 상수의 이름 자체(예: "VIP", "GOLD")를 문자열로 반환합니다.
        // name()은 Enum 클래스에 내장된 메소드입니다.
        return name();
    }
}
