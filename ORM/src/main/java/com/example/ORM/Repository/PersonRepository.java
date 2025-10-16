package com.example.ORM.Repository;

import com.example.ORM.Person.Person;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {

    // Метод для поиска по городу
    List<Person> findByCityOfLiving(String city);

    // Метод для поиска по возрасту (меньше указанного)
    List<Person> findByAgeLessThanOrderByAgeAsc(int age);

    // Метод для поиска по имени и фамилии
    Optional<Person> findByNameAndSurname(String name, String surname);
}