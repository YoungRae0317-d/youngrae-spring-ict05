package spring.mvc.basic_ict05.ch08;

import org.springframework.stereotype.Component;

@Component("apple")
public class AppleSpeaker {
	
	public void volumUp() {
		System.out.println("AppleSpeaker - volumUp()");
	}

	public void volumDown() {
		System.out.println("AppleSpeaker - volumDown()");
	}

}
