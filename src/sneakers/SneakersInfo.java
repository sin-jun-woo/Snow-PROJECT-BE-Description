package sneakers; // 이 클래스가 'sneakers' 패키지에 속해 있음을 선언합니다.

import enums.Feature; // 'enums' 패키지에서 Feature 열거형(enum)을 가져옵니다.

import java.util.List; // List 인터페이스를 가져옵니다. (데이터 목록을 다루기 위함)
import java.util.stream.Collectors; // Java Stream API의 Collectors 클래스를 가져옵니다. (스트림 결과를 컬렉션으로 변환하기 위함)
import java.util.stream.Stream; // Java Stream API의 Stream 클래스를 가져옵니다. (데이터를 스트림 형태로 처리하기 위함)

// 운동화의 상세 정보(모델명, 가격, 특징)를 담는 클래스입니다.
public class SneakersInfo {
    private String modelName; // 운동화 모델명을 저장하는 문자열 변수입니다.
    private long price; // 운동화 가격을 저장하는 long 타입 변수입니다.

    private List<Feature> feature; // 운동화의 특징들을 Feature 열거형 리스트로 저장하는 변수입니다.


    // SneakersInfo 객체를 생성할 때 호출되는 생성자입니다.
    // 모델명, 가격, 그리고 특징들을 문자열 배열로 받아서 객체를 초기화합니다.
    public SneakersInfo(String modelName, long price, String[] featureStrings) {
        this.modelName = modelName; // 파라미터로 받은 모델명을 클래스 필드에 할당합니다.

        // 파라미터로 받은 문자열 배열(featureStrings)을 Feature 열거형 리스트로 변환하여 필드에 할당합니다.
        this.feature = Stream.of(featureStrings) // 1. 문자열 배열을 스트림(Stream)으로 변환합니다.
                .map((feature) -> Feature.valueOfTerm(feature)) // 2. 스트림의 각 문자열을 Feature.valueOfTerm 메소드를 사용해 해당하는 Feature 열거형 상수로 변환(매핑)합니다.
                .collect(Collectors.toList()); // 3. 변환된 Feature 상수들을 모아서 리스트(List)로 만듭니다.
        
        this.price = price; // 파라미터로 받은 가격을 클래스 필드에 할당합니다.
    }

    // 운동화의 특징 리스트를 반환하는 메소드(getter)입니다.
    public List<Feature> getFeature() {
        return feature;
    }

    // 운동화의 가격을 반환하는 메소드(getter)입니다.
    public long getPrice() {
        return price;
    }

    // 객체의 정보를 문자열로 표현하기 위해 Object 클래스의 toString() 메소드를 오버라이드(재정의)합니다.
    // System.out.println(sneakersInfo객체) 와 같이 호출될 때 이 형식으로 출력됩니다.
    @Override
    public String toString() {
        return "SneakersInfo{" +
                "modelName='" + modelName + '\'' +
                ", price=" + price +
                ", feature=" + feature +
                '}';
    }
}
