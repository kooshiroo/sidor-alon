package me.koosh.demo;

import org.springframework.stereotype.Component;

//@Component
public class EveningGreet implements Greet{
    @Override
    public String greet() {
        return "Good evening";
    }
}
