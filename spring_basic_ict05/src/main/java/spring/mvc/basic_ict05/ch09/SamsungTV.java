package spring.mvc.basic_ict05.ch09;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("tv")
public class SamsungTV implements TV{
	
	@Autowired
	SonySpeaker sony;
	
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
		sony.volumUp();
	}

	@Override
	public void volumDown() {
		sony.volumDown();
	}
}
