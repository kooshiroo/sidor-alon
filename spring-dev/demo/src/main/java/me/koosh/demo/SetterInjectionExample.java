package me.koosh.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

//@Component
public class SetterInjectionExample implements Example {
    private SomeService someService;

    @Autowired
    public void setSomeService(SomeService someService) {
        this.someService = someService;
    }

    @Override
    public void run() {
        System.out.println("setter injection");
        someService.doService();
    }

}
