package spring.core.autowirin10.exampls;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

 public class MainClass {

	 public static void main(String[] args) {
		
		ApplicationContext context = new AnnotationConfigApplicationContext(ConfigFile.class);

		Student s = context.getBean(Student.class);
		s.display();
	}
}


/*@Autowired Annotation in Spring

@Autowired is a Spring annotation used for automatic dependency injection.
 It allows Spring to resolve and inject collaborating beans into your class without explicitly defining them in XML.
 * Reduces boilerplate XML configuration
 * 
 * Enables clean, annotation-based DI
 * 
 * Works with constructor, setter, and field injection
 * 
 * Improves readability and maintainability of code
 */