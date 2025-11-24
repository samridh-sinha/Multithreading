package org.example.DesignPattern;

import java.util.List;

public class Tester {

    public static void main(String[] args) {
        Person person = new Person("Name1", List.of("Java", "aws"));
        List<String> skills = person.getSkills();
        System.out.println(skills);
    }
}
