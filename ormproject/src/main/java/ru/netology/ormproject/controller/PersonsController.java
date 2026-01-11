package ru.netology.ormproject.controller;

import org.springframework.web.bind.annotation.*;
import ru.netology.ormproject.model.Person;
import ru.netology.ormproject.model.PersonPrKey;
import ru.netology.ormproject.service.PersonsService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/persons")
public class PersonsController {
    public PersonsService service;

    public PersonsController(PersonsService service){
        this.service = service;
    }

    @PostMapping
    public void savePerson(@RequestBody Person person){
        service.save(person);
    }

    @GetMapping
    public List<Person> getAll(){
        return service.getAll();
    }

    @PutMapping
    public void update(@RequestParam("name") String name,
                       @RequestParam("surname") String surname,
                       @RequestParam("age") int age,
                       @RequestBody Person person){
        PersonPrKey id = new PersonPrKey(name,surname,age);
        service.updateById(id, person);
    }

    @DeleteMapping
    public void delete(@RequestParam("name") String name,
                       @RequestParam("surname") String surname,
                       @RequestParam("age") int age){
        PersonPrKey id = new PersonPrKey(name,surname,age);
        service.deleteById(id);
    }

    @GetMapping("/by-city")
    public List<Person> getPersonByCity(@RequestParam("city") String city){
        return service.getPersonByCity(city);
    }

    @GetMapping("/by-age")
    public List<Person> getPersonByCity(@RequestParam("age") int age){
        return service.getPersonByAge(age);
    }

    @GetMapping("/by-name-and-surname")
    public List<Optional<Person>> getPersonByCity(@RequestParam("name") String name, @RequestParam("surname") String surname){
        return service.getPersonByNameAndSurname(name, surname);
    }

}
