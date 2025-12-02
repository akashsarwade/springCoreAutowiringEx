package spring.core.autowirin10.exampls;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration

public class ConfigFile {

	

	@Bean
	Address addrOjb() {
		Address address = new Address();
		address.setHouseNo(226);
		address.setCity("PUNE");
		address.setPincode(54849);
		return address;
	}

	@Bean
	Student stdObj() {
		Student std = new Student();
		std.setId(583);
		std.setName("Rohini Sarwade");
//		std.setAddress(addrOjb());//this is manual DI instead use @Autowired
//		std.setSubjects(subObj());//this is manual DI instead use @Autowired
		return std;
	}

	@Bean
	Subjects subObj() {
		Subjects subjects = new Subjects();
		List<String> subList = new ArrayList<>();
		subList.add("Java");
		subList.add("C++");
		subList.add("AWS");
		subList.add("Spring");
		subjects.setSubjects(subList);
		return subjects;
	}
}
