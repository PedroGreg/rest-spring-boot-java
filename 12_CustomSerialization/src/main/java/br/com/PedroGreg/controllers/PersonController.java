package br.com.PedroGreg.controllers;

import br.com.PedroGreg.data.dto.PersonDTO;
import br.com.PedroGreg.model.Person;
import br.com.PedroGreg.services.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/person/v1")
public class PersonController {

    @Autowired
    private PersonService service;

// @RequestMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.GET)
//    public ResponseEntity<Person> findById(@PathVariable("id") String id){
//
//        return ResponseEntity.ok(service.findById(id));
//    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<PersonDTO> findAll(){
        List<PersonDTO> all = service.findAll().stream().map(personDTO -> {
            personDTO.setBirthDay(new Date());
            return personDTO;
        }).collect(Collectors.toList());
        return all;
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public PersonDTO findById(@PathVariable("id") Long id){
        var dto = service.findById(id);
        dto.setBirthDay(new Date());
            dto.setPhoneNumber("+55 (32) 9283-1200");
            dto.setSensitiveData("Foo Bar");
        return dto;
    }

    @PostMapping(value = "/create",
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public PersonDTO create(@RequestBody PersonDTO person){
        return service.create(person);
    }

    @PutMapping(value = "/update/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public PersonDTO update(@RequestBody PersonDTO person, @PathVariable("id") Long id){
        return service.update(person, id);
    }

    @DeleteMapping(value = "/delete/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<?> delete(@PathVariable("id") Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

}
