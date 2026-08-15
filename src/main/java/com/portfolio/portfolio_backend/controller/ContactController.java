package com.portfolio.portfolio_backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.DeleteExchange;

import com.portfolio.portfolio_backend.entity.Contact;
import com.portfolio.portfolio_backend.service.ContactService;

import jakarta.websocket.server.PathParam;

import java.util.*;
@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins="http://localhost:5173")
public class ContactController {
	private final ContactService cs;
	
	public ContactController(ContactService cs) {
		this.cs=cs;
	}
	@PostMapping
	public ResponseEntity<Contact> createContact(@RequestBody Contact contact){
		Contact savedContact=cs.saveContact(contact);
		return ResponseEntity.ok(savedContact);
	}
	
	@GetMapping
	public ResponseEntity<List<Contact>> getAllContacts(){
		List<Contact> c=cs.getAllContacts();
		return ResponseEntity.ok(c);
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteContact(@PathVariable
			 Long id){
		cs.deleteContact(id);
		return ResponseEntity.noContent().build();
	}
}
