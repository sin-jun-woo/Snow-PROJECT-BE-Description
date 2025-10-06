package sneakers; // 이 클래스가 'sneakers' 패키지에 속해 있음을 선언합니다.

// 운동화 배송에 필요한 정보(모델명, 배송 시간, 비용)를 담는 클래스입니다.
public class SneakerPackageInfo {
    private String modelName; // 운동화 모델명을 저장하는 문자열 변수입니다.
    private long hoursForDeliver; // 배송에 소요되는 시간을 저장하는 long 타입 변수입니다.
    private long cost; // 배송 비용을 저장하는 long 타입 변수입니다.

    // SneakerPackageInfo 객체를 생성할 때 호출되는 생성자입니다.
    // 모델명, 배송 소요 시간, 비용을 파라미터로 받아 객체를 초기화합니다.
    public SneakerPackageInfo(String modelName, long hoursForDeliver, long cost) {
        this.modelName = modelName; // 파라미터로 받은 모델명을 클래스 필드에 할당합니다.
        this.hoursForDeliver = hoursForDeliver; // 파라미터로 받은 배송 시간을 클래스 필드에 할당합니다.
        this.cost = cost; // 파라미터로 받은 비용을 클래스 필드에 할당합니다.
    }

    // 객체의 정보를 문자열로 표현하기 위해 Object 클래스의 toString() 메소드를 오버라이드(재정의)합니다.
    // System.out.println(sneakerPackageInfo객체) 와 같이 호출될 때 이 형식으로 출력됩니다.
    @Override
    public String toString() {
        return "SneakerPackageInfo{" +
                "modelName='" + modelName + '\'' +
                ", hoursForDeliver=" + hoursForDeliver +
                ", cost=" + cost +
                '}';
    }

    // 배송 소요 시간을 반환하는 메소드(getter)입니다.
    public long getHoursForDeliver() {
        return hoursForDeliver;
    }

    // 배송 비용을 반환하는 메소드(getter)입니다.
    public long getCost() {
        return cost;
    }
}
