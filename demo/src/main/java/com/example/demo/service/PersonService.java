package com.example.demo.service;

import com.example.demo.model.Person;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PersonService {

    private List<Person> people;

    @PostConstruct
    public void initializePeople() {
        people = new ArrayList<>(List.of(
                new Person("Anna", "Kowalska"),
                new Person("Jan", "Nowak")
        ));
    }

    public List<Person> getPeople() {
        return people;
    }

    public Person getPerson(int index) {
        return people.get(index);
    }

    public void addPerson(Person person) {
        people.add(person);
    }

    public void setPerson(int index, Person person) {
        people.set(index, person);
    }

    public Person removePerson(int index) {
        return people.remove(index);
    }
}
