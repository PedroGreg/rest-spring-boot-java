package br.com.PedroGreg.services;

import br.com.PedroGreg.exception.ResourceNotFoundException;
import br.com.PedroGreg.model.Person;
import br.com.PedroGreg.repository.PersonRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PersonService {

    private final AtomicLong counter = new AtomicLong();

    @Autowired
    PersonRepository repository;

    private Logger logger = LoggerFactory.getLogger(PersonService.class.getName());

    public List<Person> findAll(){
        logger.info("Finding all People");

//        List<Person> people = new ArrayList<Person>();
//        for(int i = 0; i < 8; i++){
//            Person person = mockPerson(i);
//            people.add(person);
//        }
        return repository.findAll();
    }

    public Person findById(Long id){
        logger.info("Finding one person");

//        Person person = new Person();
//        person.setId(counter.incrementAndGet());
//        person.setFirstName("Pedro");
//        person.setLastName("Gregorio");
//        person.setAddress("Address 01 - MG");
//        person.setGender("Male");
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("No records found for this ID"));
    }

    public Person create(Person person){
        logger.info("Creating one person");

        return repository.save(person);
    }

    public Person update(Person person, Long id){
        logger.info("Updating one person id: " + id);

        Person entity = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("No records found for this ID"));
        //Person entity = repository.findById(person.getId()).orElseThrow(() -> new ResourceNotFoundException("No records found for this ID"));

        entity.setFirstName(person.getFirstName());
        entity.setLastName(person.getLastName());
        entity.setAddress(person.getAddress());
        entity.setGender(person.getGender());

        return repository.save(entity);
    }

    public void delete(Long id) {
        logger.info("Deleting one person id: " + id);

        Person entity = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("No records found for this ID"));

        repository.delete(entity);
    }

//    private Person mockPerson(int i){
//        Person person = new Person();
//        person.setId(counter.incrementAndGet());
//        person.setFirstName("Person: " + i);
//        person.setLastName("LastName: " + i);
//        person.setAddress("Address 01 - MG");
//        if(i % 2 == 0)
//            person.setGender("Male");
//        else
//            person.setGender("Female");
//        return person;
//    }
}
