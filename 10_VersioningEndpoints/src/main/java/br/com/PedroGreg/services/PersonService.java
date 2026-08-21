package br.com.PedroGreg.services;

import br.com.PedroGreg.data.dto.v1.PersonDTO;
import br.com.PedroGreg.data.dto.v2.PersonDTOV2;
import br.com.PedroGreg.exception.ResourceNotFoundException;
import static br.com.PedroGreg.mapper.ObjectMapper.parseListObjects;
import static br.com.PedroGreg.mapper.ObjectMapper.parseObject;

import br.com.PedroGreg.mapper.custom.PersonMapper;
import br.com.PedroGreg.model.Person;
import br.com.PedroGreg.repository.PersonRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PersonService {

    private final AtomicLong counter = new AtomicLong();

    @Autowired
    PersonRepository repository;

//    @Autowired
//    PersonMapper converter;

    PersonMapper converter = new PersonMapper();

    public PersonService(PersonMapper converter){
        this.converter = converter;
    }

    private Logger logger = LoggerFactory.getLogger(PersonService.class.getName());

    public List<PersonDTO> findAll(){
        logger.info("Finding all People");

 /*       List<Person> people = new ArrayList<Person>();
        for(int i = 0; i < 8; i++){
            PersonDTO person = mockPerson(i);
            people.add(person);
        }*/
        return parseListObjects(repository.findAll(), PersonDTO.class);
    }

    public PersonDTO findById(Long id){
        logger.info("Finding one person");

//        Person person = new Person();
//        person.setId(counter.incrementAndGet());
//        person.setFirstName("Pedro");
//        person.setLastName("Gregorio");
//        person.setAddress("Address 01 - MG");
//        person.setGender("Male");
//        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("No records found for this ID"));
        var entity = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("No records found for this ID"));
        return parseObject(entity, PersonDTO.class);
    }

    public PersonDTO create(PersonDTO person){
        logger.info("Creating one person");
        var entity = parseObject(person, Person.class);
        return parseObject(repository.save(entity), PersonDTO.class);
    }

    public PersonDTOV2 createV2(PersonDTOV2 person){
        logger.info("Creating one person V2");
        var entity = converter.convertDTOToEntity(person);
        return converter.convertEntityToDTO(repository.save(entity));
    }

    public PersonDTO update(PersonDTO person, Long id){
        logger.info("Updating one person id: " + id);

        Person entity = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("No records found for this ID"));
        //Person entity = repository.findById(person.getId()).orElseThrow(() -> new ResourceNotFoundException("No records found for this ID"));
        entity.setFirstName(person.getFirstName());
        entity.setLastName(person.getLastName());
        entity.setAddress(person.getAddress());
        entity.setGender(person.getGender());

        return parseObject(repository.save(entity), PersonDTO.class);
    }

    public PersonDTOV2 update(PersonDTOV2 person, Long id){
        logger.info("Updating one person id: " + id);

        Person entity = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("No records found for this ID"));
        //Person entity = repository.findById(person.getId()).orElseThrow(() -> new ResourceNotFoundException("No records found for this ID"));
        entity.setFirstName(person.getFirstName());
        entity.setLastName(person.getLastName());
        entity.setAddress(person.getAddress());
        entity.setGender(person.getGender());
//        entity.setBirthDay(person.getBirthDay());

        return converter.convertEntityToDTO(repository.save(entity));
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
