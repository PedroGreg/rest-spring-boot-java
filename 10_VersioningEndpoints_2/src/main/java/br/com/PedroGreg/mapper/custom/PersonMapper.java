package br.com.PedroGreg.mapper.custom;

import br.com.PedroGreg.data.dto.v2.PersonDTOV2;
import br.com.PedroGreg.model.Person;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class PersonMapper {
    public PersonDTOV2 convertEntityToDTO(Person person){
        PersonDTOV2 dto = new PersonDTOV2();
        dto.setId(person.getId());
        dto.setFirstName(person.getFirstName());
        dto.setLastName(person.getLastName());
        dto.setAddress(person.getAddress());
        dto.setGender(person.getGender());
        dto.setBirthDay(new Date());
        return dto;
    }

    public Person convertDTOtoEntity(PersonDTOV2 persondto){
        Person entity = new Person();
        entity.setId(persondto.getId());
        entity.setFirstName(persondto.getFirstName());
        entity.setLastName(persondto.getLastName());
        entity.setAddress(persondto.getAddress());
        entity.setGender(persondto.getGender());
        return entity;
    }
}
