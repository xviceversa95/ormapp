package ru.netology.ormproject.controller;

import org.springframework.web.bind.annotation.*;
import ru.netology.ormproject.model.Person;
import ru.netology.ormproject.service.PersonsService;

import java.util.List;

@RestController
@RequestMapping("/persons")
public class PersonsController {
    public PersonsService service;

    public PersonsController(PersonsService service){
        this.service = service;
    }
    @GetMapping("/by-city")
    public List<Person> getPersonByCity(@RequestParam("city") String city){
        return service.getPersonByCity(city);
    }
}
