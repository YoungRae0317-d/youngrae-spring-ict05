package spring.mvc.basic_ict05.ch05;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.GenericXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		
		AbstractApplicationContext context = new GenericXmlApplicationContext("appContext_05.xml");
		
		LgTV tv = (LgTV) context.getBean("tv");
		tv.powerOn();
		tv.powerOff();
		tv.volumUp();
		tv.volumDown();
		tv.printInfo();
		
		context.close();
		
	}

}
