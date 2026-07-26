package com.example.demo.service;

import com.example.demo.entity.Contact;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.ClientRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Transactional(readOnly = true)
public class ContactCrudService {

    ClientRepository clientRepository;

    @Transactional
    public Contact save(Contact contact) {
        return clientRepository.save(contact);
    }

    public Contact findById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        String.format("Contact not found, contact.id = [%s]", id)
                ));
    }

    public List<Contact> findAll() {
        return clientRepository.findAll();
    }

    @Transactional
    public void softDelete(Long id) {
        Contact contact = findById(id);
        contact.setDeletedAt(OffsetDateTime.now());
        clientRepository.save(contact);
    }
}