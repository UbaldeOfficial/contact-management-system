package com.ubalde.contact.contactsRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ubalde.contact.model.Contacts;

public interface ContactsRepository extends JpaRepository<Contacts, Integer> {
}
