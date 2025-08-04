package spring.mvc.basic_ict05.ch03;

public class SamsungTV implements TV{
	
	SonySpeaker sony = null;
	
	public SamsungTV() {
		System.out.println("디폴트 생성자");
	}

	@Override
	public void powerOn() {
		System.out.println("SamsungTV - powerOn()");
	}

	@Override
	public void powerOff() {
		System.out.println("SamsungTV - powerOff()");
	}

	@Override
	public void volumUp() {
		//System.out.println("SamsungTV - volumUp()");
		sony = new SonySpeaker();
		sony.volumUp();
	}

	@Override
	public void volumDown() {
		//System.out.println("SamsungTV - volumDown()");
		sony = new SonySpeaker();
		sony.volumDown();
	}

}
