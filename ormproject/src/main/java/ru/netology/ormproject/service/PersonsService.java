package ru.netology.ormproject.service;

import org.springframework.stereotype.Service;
import ru.netology.ormproject.model.Person;
import ru.netology.ormproject.model.PersonPrKey;
import ru.netology.ormproject.repository.PersonsRepository;

import java.util.List;
import java.util.Optional;

@Service
public class PersonsService {
    public PersonsRepository repository;

    public PersonsService(PersonsRepository repository){
        this.repository = repository;
    }

    public List<Person> getPersonByCity(String city){
        return repository.findByCityOfLiving(city);
    }

    public List<Person> getPersonByAge(int age){
        return repository.findByKey_AgeLessThanEqualOrderByKey_AgeAsc(age);
    }

    public List<Optional<Person>> getPersonByNameAndSurname(String name, String surname) {
        return repository.findByKey_nameAndKey_Surname(name, surname);
    }

    public void save(Person person){
        repository.save(person);
    }

    public List<Person> getAll(){
        return repository.findAll();
    }

    public Optional<Person> findById(PersonPrKey id){
        return repository.findById(id);
    }

    public void deleteById(PersonPrKey id){
      repository.deleteById(id);
    }

    public void updateById(PersonPrKey id, Person person){
        Optional<Person> personFound = repository.findById(id);

        if (personFound.isPresent()) {
            Person personChange = personFound.get();
            repository.delete(personChange);
            repository.save(person);
        }
    }
}
