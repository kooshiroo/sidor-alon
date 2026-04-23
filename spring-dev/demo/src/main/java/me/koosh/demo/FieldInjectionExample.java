package me.koosh.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

//@Component
public class FieldInjectionExample implements Example {
    @Autowired
    private SomeService someService;
    // フィールドインジェクション

    @Override
    public void run() {
        System.out.println("field injection");
        someService.doService();
    }
}
