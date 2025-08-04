package spring.mvc.basic_ict05.ch11;

import org.springframework.stereotype.Component;

@Component("sony")
public class SonySpeaker implements Speaker{
	
	@Override
	public void volumUp() {
		System.out.println("SonySpeaker - volumUp()");
	}
	@Override
	public void volumDown() {
		System.out.println("SonySpeaker - volumDown()");
	}
}
