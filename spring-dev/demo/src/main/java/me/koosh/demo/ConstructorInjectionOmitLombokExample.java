package me.koosh.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

//@Component
@RequiredArgsConstructor
public class ConstructorInjectionOmitLombokExample implements Example {
    private final SomeService someService;

    public void run() {
        someService.doService();
    }
}
