package ru.netology.ormproject.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ru.netology.ormproject.model.Person;
import ru.netology.ormproject.model.PersonPrKey;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonsRepository extends JpaRepository<Person, PersonPrKey> {

    // CRUD - операции добавились при наследовании от JpaRepository

    public List<Person>findByCityOfLiving(String city);
    public List<Person>findByKey_AgeLessThanEqualOrderByKey_AgeAsc(int age);
    public List<Optional<Person>>findByKey_nameAndKey_Surname(String name, String surname);

}
