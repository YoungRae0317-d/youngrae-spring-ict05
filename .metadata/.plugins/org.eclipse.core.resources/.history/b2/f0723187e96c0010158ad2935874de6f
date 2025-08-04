package spring.mvc.basic_ict05.ch02;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.GenericXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		
		AbstractApplicationContext context = new GenericXmlApplicationContext("appContext_02.xml");
		
		LgTV tv = (LgTV) context.getBean("tv");
		tv.powerOn();
		tv.powerOff();
		tv.volumUp();
		tv.volumDown();
		
		context.close();
		
	}

}
