package me.koosh.demo.config;

import me.koosh.demo.BusinessLogic;
import me.koosh.demo.SampleLogic;
import me.koosh.demo.TestLogic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean(name = "test")
    public BusinessLogic dataLogic() {
        return new TestLogic();
    }

    @Bean(name = "sample")
    public BusinessLogic viewLogic() {
        return new SampleLogic();
    }
}
