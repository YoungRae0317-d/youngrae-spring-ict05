package spring.mvc.basic_ict05.ch09;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.GenericXmlApplicationContext;

public class Main {
	public static void main(String[] args) {

		
		// GenericXmlApplicationContext => 파일 시스템이나 클래스 경로에 있는 XML 설정 파일을 로딩하여 구동하는 컨테이너.
		AbstractApplicationContext context = 
			new GenericXmlApplicationContext("appContext_09.xml");
		
		
		//3.실행 : Main 클래스 우클릭 > Run As > Java Application
		SamsungTV tv3 = (SamsungTV)context.getBean("tv");
		tv3.powerOn();
		tv3.powerOff();
		tv3.volumUp();
		tv3.volumDown();
		context.close();
	}
}
