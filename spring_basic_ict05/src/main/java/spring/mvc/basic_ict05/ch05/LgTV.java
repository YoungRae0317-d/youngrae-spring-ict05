package spring.mvc.basic_ict05.ch05;

public class LgTV implements TV{
	
	private AppleSpeaker apple;
	private String brand;
	private int price;
	private int bonusPoint;
	
	public LgTV() {}
	
	public LgTV(AppleSpeaker apple, String brand, int price, int bonusPoint) {
		this.apple = apple;
		this.brand = brand;
		this.price = price;
		this.bonusPoint = bonusPoint;
	}
	
	@Override
	public void powerOn() {
		System.out.println("LgTV - powerOn()");
	}

	@Override
	public void powerOff() {
		System.out.println("LgTV - powerOff()");
	}

	@Override
	public void volumUp() {
		apple = new AppleSpeaker();
		apple.volumUp();
	}

	@Override
	public void volumDown() {
		apple = new AppleSpeaker();
		apple.volumDown();
	}
	
	public void printInfo() {
		System.out.println("주소값 : " + apple);
		System.out.println("브랜드 : " + brand);
		System.out.println("가격 : " + price);
		System.out.println("보너스포인트 : " + bonusPoint);
	}

}
