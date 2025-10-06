package customers; // 이 클래스가 'customers' 패키지에 속해 있음을 선언합니다.

import enums.CustomerLevel; // 'enums' 패키지에서 CustomerLevel 열거형을 가져옵니다.
import enums.Feeling; // 'enums' 패키지에서 Feeling 열거형을 가져옵니다.
import sneakers.Sneakers; // 'sneakers' 패키지에서 Sneakers 클래스를 가져옵니다.
import workers.Staff; // 'workers' 패키지에서 Staff 클래스를 가져옵니다.

// 모든 고객 유형(VIP, GOLD, SILVER)의 공통적인 속성과 행동을 정의하는 추상 클래스입니다.
// 'abstract' 키워드는 이 클래스로 직접 객체를 생성할 수 없음을 의미하며, 상속을 통해서만 사용될 수 있습니다.
public abstract class Customer {
    protected CustomerLevel customerLevel; // 고객의 등급을 저장하는 필드입니다. 자식 클래스에서 설정됩니다.
    protected String customerName; // 고객의 이름을 저장하는 필드입니다.
    protected Long cache; // 고객이 가진 예산(현금)을 저장하는 필드입니다.
    protected String sneakerModel; // 고객이 구매하려는 운동화 모델명을 저장하는 필드입니다.
    protected Boolean likeDelivery; // 고객의 배송 선호 여부를 저장하는 필드입니다. (true: 선호, false: 비선호)
    protected Feeling myFeeling; // 고객의 현재 기분 상태를 저장하는 필드입니다.

    // Customer 객체를 생성할 때 호출되는 생성자입니다.
    // 자식 클래스(VIPCustomer 등)에서 super()를 통해 호출됩니다.
    public Customer(String customerName, Long cache, String sneakerModel, Boolean likeDelivery) {
        this.customerName = customerName; // 파라미터로 받은 고객 이름을 필드에 할당합니다.
        this.cache = cache; // 파라미터로 받은 예산을 필드에 할당합니다.
        this.sneakerModel = sneakerModel; // 파라미터로 받은 운동화 모델명을 필드에 할당합니다.
        this.likeDelivery = likeDelivery; // 파라미터로 받은 배송 선호 여부를 필드에 할당합니다.
        this.myFeeling = Feeling.NORMAL; // 고객의 초기 기분은 '보통'으로 설정합니다.
    }

    // 객체의 정보를 문자열로 표현하기 위해 Object 클래스의 toString() 메소드를 오버라이드(재정의)합니다.
    @Override
    public String toString() {
        return "Customer{" +
                "customerLevel=" + customerLevel +
                ", customerName='" + customerName + '\'' +
                ", cache=" + cache +
                ", sneakerModel='" + sneakerModel + '\'' +
                ", likeDelivery=" + likeDelivery +
                ", myFeeling=" + myFeeling +
                '}';
    }

    // 고객이 직원에게 운동화 정보를 물어보는 행동을 정의한 메소드입니다.
    public void askNikeSneakerToStaff(Staff staff) {
        System.out.printf("손님: %s에 대해서 알려주세요\n", this.sneakerModel); // 고객이 질문하는 메시지를 출력합니다.
        staff.answerNikeSneakerInfo(this.sneakerModel); // 직원 객체의 정보 안내 메소드를 호출합니다.
    }

    // 고객이 직원에게 운동화 가격을 물어보고 그 가격을 반환받는 메소드입니다.
    public long askAndGetSneakerPriceFromStaff(Staff staff) {
        // 직원 객체의 가격 안내 메소드를 호출하고, 그 결과를 반환합니다.
        return staff.answerNikeSneakerPrice(sneakerModel);
    }

    // 고객이 원하는 운동화 모델명을 반환하는 메소드(getter)입니다.
    public String getSneakerModel() {
        return sneakerModel;
    }

    // 고객이 특정 금액을 지불할 수 있는지(예산이 충분한지) 확인하는 메소드입니다.
    public boolean isAffordable(long cacheRequired) {
        return this.cache >= cacheRequired; // 현재 예산이 요구 금액보다 크거나 같으면 true를 반환합니다.
    }

    // 고객이 구매를 포기하고 떠날 때의 행동을 정의한 메소드입니다.
    public void sayBye() {
        System.out.printf("손님: 아.. 그럼, 다음에 올게요~ 기분이 %s 이고, 잔액 %d 남았습니다.\n", this.myFeeling, this.cache);
    }

    // 고객이 주문 의사를 밝히는 행동을 정의한 메소드입니다.
    public void sayOrder() {
        System.out.printf("손님: 네 좋네요, %s 주문 계속 진행할게요.\n", this.sneakerModel);
    }

    // 고객이 운동화 가격을 결제하는 행동을 정의한 메소드입니다.
    public long makePayment(long nikePrice) {
        // 등급별 할인율이 적용된 최종 가격을 계산합니다.
        long finalPrice = calculateNikePrice(nikePrice);
        this.cache -= finalPrice; // 예산에서 최종 가격만큼 차감합니다.
        return finalPrice; // 실제 지불한 금액을 반환합니다.
    }

    // 고객이 배송비를 결제하는 행동을 정의한 메소드입니다.
    public long makeDeliveryPayment(long cost) {
        // 등급별 할인율이 적용된 최종 배송비를 계산합니다.
        long finalCost = calculateDeliveryCost(cost);
        this.cache -= finalCost; // 예산에서 최종 배송비만큼 차감합니다.
        return finalCost; // 실제 지불한 배송비를 반환합니다.
    }

    // 운동화 가격을 계산하는 메소드입니다. 기본적으로는 할인이 없습니다.
    // VIP, GOLD 등급의 자식 클래스에서 이 메소드를 재정의(Override)하여 할인율을 적용합니다.
    public long calculateNikePrice(long nikePrice){
        return nikePrice;
    }
    // 배송비를 계산하는 메소드입니다. 기본적으로는 할인이 없습니다.
    // VIP, GOLD 등급의 자식 클래스에서 이 메소드를 재정의(Override)하여 할인율을 적용합니다.
    public long calculateDeliveryCost(long cost){
        return cost;
    }

    // 고객의 등급을 반환하는 메소드(getter)입니다.
    public CustomerLevel getCustomerLevel() {
        return customerLevel;
    }

    // 고객의 이름을 반환하는 메소드(getter)입니다.
    public String getCustomerName() {
        return customerName;
    }

    // 고객이 구매한 운동화를 착용(수령)하는 행동을 정의한 메소드입니다.
    public void wearSneakers(Sneakers nikeSneakers) {
        this.myFeeling = Feeling.GOOD; // 기분이 '좋음'으로 바뀝니다.
        // 운동화 착용 후 소감과 현재 상태를 출력합니다.
        System.out.printf("손님: 이 신발은 %s 의 특징이 느껴지네요, 기분이 %s 이고, 잔액 %d 남았습니다.\n",nikeSneakers.getSneakersInfo().getFeature(), this.myFeeling, this.cache);
    }

    // 고객이 배송을 선호하는지 여부를 반환하는 메소드입니다.
    public boolean isLikeDelivery() {
        return likeDelivery;
    }

    // 고객이 환불을 요청하는 행동을 정의한 메소드입니다.
    public void requireRefund(String modelName) {
        this.myFeeling = Feeling.BAD; // 기분이 '나쁨'으로 바뀝니다.
        System.out.printf("손님: 배송료가 너무 비싸네요, %s 환불 해주세요\n", modelName);
    }

    // 고객이 환불금을 받는 행동을 정의한 메소드입니다.
    public void getRefund(long refundCache) {
        this.cache += refundCache; // 예산에 환불받은 금액을 더합니다.
    }
}
