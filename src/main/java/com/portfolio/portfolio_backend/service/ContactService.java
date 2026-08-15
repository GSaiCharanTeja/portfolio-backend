package com.portfolio.portfolio_backend.service;
import java.util.*;
import org.springframework.stereotype.Service;

import com.portfolio.portfolio_backend.entity.Contact;
import com.portfolio.portfolio_backend.repository.ContactRepository;
@Service
public class ContactService {
	private final ContactRepository cr;
	public ContactService(ContactRepository cr) {
		this.cr=cr;
	}
	
	public Contact saveContact(Contact contact) {
		return cr.save(contact);
	}
	
	public List<Contact> getAllContacts(){
		return cr.findAll();
	}
	
	public void deleteContact(Long id){
		cr.deleteById(id);
	}
}
