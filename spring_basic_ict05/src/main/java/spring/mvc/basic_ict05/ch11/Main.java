package spring.mvc.basic_ict05.ch11;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.GenericXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		
		AbstractApplicationContext context = new GenericXmlApplicationContext("appContext_11.xml");
		
		LgTV tv = (LgTV) context.getBean("lgtv");
		tv.powerOn();
		tv.powerOff();
		tv.volumUp();
		tv.volumDown();
		
		context.close();
		
	}

}
