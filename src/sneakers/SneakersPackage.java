package sneakers; // 이 클래스가 'sneakers' 패키지에 속해 있음을 선언합니다.

// 운동화 포장 상자를 나타내는 클래스입니다.
public class SneakersPackage {
    // 포장 상자 안에 들어있는 운동화(Sneakers) 객체를 저장하기 위한 private 필드입니다.
    private Sneakers sneakers;

    // SneakersPackage 객체를 생성하기 위한 기본 생성자입니다.
    // 이 생성자는 특별한 초기화 작업을 수행하지 않습니다.
    public SneakersPackage() {
    }

    // 포장 상자 안에 운동화 객체를 넣는 메소드(setter)입니다.
    public void setSneakers(Sneakers sneakers) {
        // 파라미터로 전달받은 sneakers 객체를 이 클래스의 sneakers 필드에 할당합니다.
        this.sneakers = sneakers;
    }

    // 포장 상자를 열어(unbox) 안에 있는 운동화 객체를 꺼내는 메소드입니다.
    public Sneakers beUnBoxed() {
        // 이 포장 상자가 현재 담고 있는 sneakers 객체를 반환합니다.
        return sneakers;
    }
}
