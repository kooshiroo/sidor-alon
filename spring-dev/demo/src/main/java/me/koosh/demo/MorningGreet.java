package me.koosh.demo;

import org.springframework.stereotype.Component;

//@Component
public class MorningGreet implements Greet{
    @Override
    public String greet() {
        return "Good morning";
    }
}
