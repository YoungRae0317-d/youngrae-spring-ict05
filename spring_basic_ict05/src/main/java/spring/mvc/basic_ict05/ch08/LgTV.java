package spring.mvc.basic_ict05.ch08;

import javax.inject.Inject;

import org.springframework.stereotype.Component;

@Component("lgtv")
public class LgTV implements TV{
	
	@Inject
	AppleSpeaker apple;	// null -> @Autowired / @Inject : 주소값이 전달된다.(100)
	
	public LgTV() {
		System.out.println("디폴트생성자");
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
		//System.out.println("LgTV - volumUp()");
		//apple = new AppleSpeaker();
		apple.volumUp();
	}

	@Override
	public void volumDown() {
		//System.out.println("LgTV - volumDown()");
		//apple = new AppleSpeaker();
		apple.volumDown();
	}

}
