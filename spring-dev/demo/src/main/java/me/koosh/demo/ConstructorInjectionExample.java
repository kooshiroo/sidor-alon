package me.koosh.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ConstructorInjectionExample implements Example {
    private final SomeService someService;

    @Override
    public void run() {
        System.out.println("constructor injection");
        someService.doService();
    }
}

