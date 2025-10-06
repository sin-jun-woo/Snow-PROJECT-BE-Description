package sneakers; // 이 클래스가 'sneakers' 패키지에 속해 있음을 선언합니다.

// 실제 '운동화' 한 켤레를 나타내는 클래스입니다.
public class Sneakers {
    // 이 운동화가 어떤 정보를 가지고 있는지(모델명, 가격, 특징 등)를 담는
    // SneakersInfo 객체를 저장하기 위한 private 필드입니다.
    private SneakersInfo sneakersInfo;

    // Sneakers 객체를 생성할 때 호출되는 생성자입니다.
    // 파라미터로 받은 운동화 정보(sneakersInfo)를 사용하여 객체를 초기화합니다.
    public Sneakers(SneakersInfo sneakersInfo) {
        // 파라미터로 받은 sneakersInfo 객체를 이 클래스의 sneakersInfo 필드에 할당합니다.
        this.sneakersInfo = sneakersInfo;
    }

    // 이 운동화의 상세 정보를 반환하는 메소드(getter)입니다.
    public SneakersInfo getSneakersInfo() {
        // 현재 이 운동화 객체가 가지고 있는 sneakersInfo 객체를 반환합니다.
        return sneakersInfo;
    }
}
