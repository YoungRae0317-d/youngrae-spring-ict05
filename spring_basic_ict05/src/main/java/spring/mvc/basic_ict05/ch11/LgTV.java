package spring.mvc.basic_ict05.ch11;

import javax.annotation.Resource; //pom.xml에 javax.annotation-api 추가하면 에러안남

import org.springframework.stereotype.Component;

@Component("lgtv")
public class LgTV implements TV{
	
	/* 
    *  방법1. @Autowired/@Inject + @Qualifier("sony")
    *  방법2. Resource(name="sony") => 객체의 이름을 이용하여 의존성주입 처리
    *  
    */
	
	@Resource(name="sony")
	private Speaker speaker;	//Speaker에 자식 객체가 여러개// null -> @Autowired / @Inject : 주소값이 전달된다.(100)
	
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
		speaker.volumUp();
	}

	@Override
	public void volumDown() {
		//System.out.println("LgTV - volumDown()");
		//apple = new AppleSpeaker();
		speaker.volumDown();
	}

}
