package me.koosh.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {
    @Autowired
    @Qualifier("test")
    private BusinessLogic business1;

    @Autowired
    @Qualifier("sample")
    private BusinessLogic business2;

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args).getBean(DemoApplication.class).exe();
	}

    private void exe() {
        business1.doLogic();
        business2.doLogic();
    }
}
