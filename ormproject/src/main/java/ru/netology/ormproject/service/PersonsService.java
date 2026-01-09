package ru.netology.ormproject.service;

import org.springframework.stereotype.Service;
import ru.netology.ormproject.model.Person;
import ru.netology.ormproject.repository.PersonsRepository;

import java.util.List;

@Service
public class PersonsService {
    public PersonsRepository repository;

    public PersonsService(PersonsRepository repository){
        this.repository = repository;
    }

    public List<Person> getPersonByCity(String city){
        return repository.getPersonByCity(city);
    }
}
