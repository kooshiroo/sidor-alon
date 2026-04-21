package me.koosh.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

//@Component
public class ConstructorInjectionExample implements Example {
    private final SomeService someService;

//    @Autowired
    public ConstructorInjectionExample(SomeService someService) {
        this.someService = someService;
    }

    @Override
    public void run() {
        someService.doService();
    }
}

