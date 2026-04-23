package me.koosh.demo;

import org.springframework.stereotype.Service;

@Service
public class TargetService {
    public void sayHello(String name) {
        System.out.printf("Hello %s!\n", name);
    }

    public void sayGoodbye(String name) {
        System.out.printf("Goodbye %s!\n", name);
    }
}
