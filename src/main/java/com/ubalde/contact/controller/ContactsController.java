package com.ubalde.contact.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.ubalde.contact.contactsRepository.ContactsRepository;
import com.ubalde.contact.model.Contacts;

@Controller
public class ContactsController {
	private final ContactsRepository repo;
	public ContactsController(ContactsRepository repo) {
		this.repo= repo;
	}
	@GetMapping("/")
	public String index(Model model){
Contacts contacts= new Contacts();
		
		model.addAttribute("contacts",contacts );
		return "index";
	
	}
//	@GetMapping("/add")
//	public String addContacts(Model model) {
//		Contacts contacts= new Contacts();
//		
//		model.addAttribute("contacts",contacts );
//		return "add";
//	}
	@PostMapping("/save")
	public String addContacts(Contacts contacts) {
		repo.save(contacts);
		return "redirect:/view";
	}
	@GetMapping("/view")
	public String viewContacts(Model model) {	
		model.addAttribute("list",repo.findAll());
		return "view";
	}
	@GetMapping("/delete/{id}")
	public String deleteContacts(@PathVariable int id) {
		repo.deleteById(id);
		return "redirect:/view";
	}
	@GetMapping("edit/{id}")
	public String editContacts(@PathVariable int id, Model model) {
		Contacts contacts = repo.findById(id).orElse(null);
		model.addAttribute("contacts", contacts);
		return "/edit";
	}
	
	@PostMapping("/update")
	public String editContacts(Contacts contacts) {	
		repo.save(contacts);
		return "redirect:/view";
	}
	
}
