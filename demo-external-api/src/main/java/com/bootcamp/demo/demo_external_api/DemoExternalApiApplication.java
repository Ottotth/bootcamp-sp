package com.bootcamp.demo.demo_external_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Step 1 : component scan (scan all classes
// Step 2 : @Controller , @Service , @Repository , @Component , @Configuration -> Bean -> Spring Context
// Step 3 : @Autowired -> Inject the bean from spring context
@SpringBootApplication
public class DemoExternalApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoExternalApiApplication.class, args);
	}

}
