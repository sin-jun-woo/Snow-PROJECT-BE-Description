package enums; // 이 열거형(enum)이 'enums' 패키지에 속해 있음을 선언합니다.

// 운동화의 특징을 정의하는 열거형(enum)입니다.
public enum Feature {
    // 열거형의 각 상수를 정의합니다.
    // 각 상수는 (한글 특징, 영문 특징) 형식의 값을 가집니다.
    UNKNOWN("모름", "unknown"),
    STABILITY("안정성", "Stability"),
    COMFORT("편안함", "Comfort"),
    CLASSIC("클래식함", "Classic"),
    TRENDINESS("트렌디함", "Trendiness"),
    DURABILITY("내구성", "Durability"),
    PERFORMANCE("운동성", "Performance");

    // 각 특징의 한글 이름을 저장하기 위한 private 필드입니다.
    private String koreanFeature;
    // 각 특징의 영문 이름을 저장하기 위한 private 필드입니다.
    private String englishFeature;

    // Feature 열거형의 생성자입니다.
    // 열거형의 생성자는 외부에서 호출할 수 없으며(private이 기본),
    // 위의 상수들이 정의될 때 내부적으로만 호출됩니다.
    Feature(String koreanFeature, String englishFeature) {
        // 파라미터로 받은 한글 이름을 koreanFeature 필드에 할당합니다.
        this.koreanFeature = koreanFeature;
        // 파라미터로 받은 영문 이름을 englishFeature 필드에 할당합니다.
        this.englishFeature = englishFeature;
    }

    // 문자열(한글 또는 영문)을 받아 해당하는 Feature 상수를 찾아 반환하는 static 메소드입니다.
    public static Feature valueOfTerm(String str){
        // Feature 열거형의 모든 상수들을 순회합니다. (values()는 모든 상수를 배열로 반환)
        for(Feature feature: values()){
            // 입력된 문자열(str)이 현재 순회 중인 상수의 영문 이름 또는 한글 이름과 일치하는지 확인합니다.
            if(str.equals(feature.englishFeature) || str.equals(feature.koreanFeature)){
                // 일치하는 상수를 찾으면 즉시 반환합니다.
                return feature;
            }
        }
        // 모든 상수를 확인했지만 일치하는 것이 없으면 UNKNOWN 상수를 반환합니다.
        return UNKNOWN;
    }

    // 객체의 정보를 문자열로 표현하기 위해 Object 클래스의 toString() 메소드를 오버라이드(재정의)합니다.
    // System.out.println(Feature.STABILITY)와 같이 호출하면 "안정성"이 출력됩니다.
    @Override
    public String toString() {
        // 현재 상수가 가지고 있는 koreanFeature 필드의 값을 반환합니다.
        return koreanFeature;
    }
}
