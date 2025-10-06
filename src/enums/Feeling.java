package enums; // 이 열거형(enum)이 'enums' 패키지에 속해 있음을 선언합니다.

// 감정 상태를 나타내는 상수들의 집합을 정의하는 열거형입니다.
public enum Feeling {
    // 열거형의 각 상수를 정의합니다.
    // 괄호 안의 문자열은 아래 생성자를 통해 각 상수의 status 필드에 저장됩니다.
    BAD("나쁨"),
    NORMAL("보통"),
    GOOD("좋음");

    // 각 감정 상태의 한글 표현을 저장하기 위한 private final 필드입니다.
    // final 키워드는 이 필드가 생성자를 통해 한 번만 초기화될 수 있음을 의미합니다.
    private final String status;

    // Feeling 열거형의 생성자입니다.
    // 열거형의 생성자는 외부에서 호출할 수 없으며(private이 기본),
    // 위의 상수들이 정의될 때 내부적으로만 호출됩니다.
    Feeling(String status) {
        // 파라미터로 받은 한글 문자열을 status 필드에 할당합니다.
        this.status = status;
    }

    // 객체의 정보를 문자열로 표현하기 위해 Object 클래스의 toString() 메소드를 오버라이드(재정의)합니다.
    // System.out.println(Feeling.GOOD)과 같이 호출하면 "좋음"이 출력됩니다.
    @Override
    public String toString() {
        // 현재 상수가 가지고 있는 status 필드의 값을 반환합니다.
        return this.status;
    }
}
