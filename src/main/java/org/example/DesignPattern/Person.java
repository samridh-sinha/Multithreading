package org.example.DesignPattern;

import java.util.ArrayList;
import java.util.List;

public final class Person {

    private final String name;
    private final List<String> skills;

    public Person(String name, List<String> skills) {
        this.name = name;
        this.skills = skills;
    }

    public String getName() {
        return name;
    }

    public List<String> getSkills() {
        return new ArrayList<>(this.skills);
    }


    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", skills=" + skills +
                '}';
    }
}
