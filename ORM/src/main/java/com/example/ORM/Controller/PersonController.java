package com.example.ORM.Controller;


import com.example.ORM.Person.Person;
import com.example.ORM.Repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
public class PersonController {

    @Autowired
    private PersonRepository personRepository;

    @GetMapping("/persons/by-city")
    public List<Person> getPersonsByCity(@RequestParam String city) {
        return personRepository.findByCityOfLiving(city);
    }

    @GetMapping("/persons/under-age")
    public List<Person> getPersonsUnderAge(@RequestParam int age) {
        return personRepository.findByAgeLessThanOrderByAgeAsc(age);
    }

    @GetMapping("/persons/by-name-surname")
    public Person getPersonByNameAndSurname(@RequestParam String name, @RequestParam String surname) {
        Optional<Person> personOpt = personRepository.findByNameAndSurname(name, surname);
        return personOpt.orElse(null); // или выберите другой способ обработки
    }
}
