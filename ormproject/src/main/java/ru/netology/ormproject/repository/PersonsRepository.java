package ru.netology.ormproject.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ru.netology.ormproject.model.Person;

import java.util.List;

@Repository
@Transactional
public class PersonsRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Person> getPersonByCity(String city){
        return entityManager.createQuery("SELECT e FROM Person e WHERE e.city_of_living = :city", Person.class)
                .setParameter("city", city)
                .getResultList();
    }
}
