package spring.injecting_set;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("com/configuration/application-context.xml");
        
        	Course bean = context.getBean("course", Course.class);
        	System.out.println(bean);
        
    }
}
