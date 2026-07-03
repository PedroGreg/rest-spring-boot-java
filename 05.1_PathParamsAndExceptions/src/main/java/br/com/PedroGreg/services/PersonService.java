package br.com.PedroGreg.services;

import br.com.PedroGreg.model.Person;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

@Service
public class PersonService {

    private final AtomicLong counter = new AtomicLong();

    private Logger logger = Logger.getLogger(PersonService.class.getName());

    public List<Person> findAll(){
        logger.info("Finding all People");

        List<Person> people = new ArrayList<Person>();
        for(int i = 0; i < 8; i++){
            Person person = mockPerson(i);
            people.add(person);
        }
        return people;
    }

    public Person findById(String id){
        logger.info("Finding one person");

        Person person = new Person();
        person.setId(counter.incrementAndGet());
        person.setFirstName("Pedro");
        person.setLastName("Gregorio");
        person.setAddress("Address 01 - MG");
        person.setGender("Male");

        return person;
    }

    public Person create(Person person){
        logger.info("Creating one person");

        return person;
    }

    public Person update(Person person, String id){
        logger.info("Updating one person id: " + id);

        return person;
    }

    public void delete(String id) {
        logger.info("Deleting one person id: " + id);

    }

    private Person mockPerson(int i){
        Person person = new Person();
        person.setId(counter.incrementAndGet());
        person.setFirstName("Person: " + i);
        person.setLastName("LastName: " + i);
        person.setAddress("Address 01 - MG");
        if(i % 2 == 0)
            person.setGender("Male");
        else
            person.setGender("Female");
        return person;
    }
}
