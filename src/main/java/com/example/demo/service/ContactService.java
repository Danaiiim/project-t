package com.example.demo.service;

import com.example.demo.entity.Contact;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Transactional(readOnly = true)
public class ContactService {

    ContactCrudService contactCrudService;

    public List<Contact> getAllContacts() {
        return contactCrudService.findAll();
    }

    public Contact getContactById(Long id) {
        return contactCrudService.findById(id);
    }

    @Transactional
    public Contact createContact(Contact contact) {
        return contactCrudService.save(contact);
    }

    @Transactional
    public void deleteContact(Long id) {
        contactCrudService.softDelete(id);
    }
}