package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.entity.Message;
import com.repository.MessageRepository;
import com.service.EncryptionService;

@RestController
@CrossOrigin(origins = {"http://localhost:5500/"}  )
public class MessageController {
	
	@Autowired
	private EncryptionService encryptionService ;
	
	@Autowired
	public MessageRepository messageRepository;
	
	@PostMapping("/encode")
	public String encode(@RequestParam String msg, @RequestParam String password  ) {
		
		Message message = new Message() ;
		String encrypted = encryptionService.encrypt();
		message.setActual(msg);
		message.setPassword(password);
		message.setEncrypted(encrypted);

		messageRepository.save(message);
		
		
		return "This is your encryption message "+ encrypted ;
		
	}
	
	@PostMapping("/decode")
	public String decode(@RequestParam String encrypted ,@RequestParam String password) {
		
		List< Message> list = messageRepository.findByEncryptedAndPassword(encrypted, password);
		
		if(list.size() == 0) {
			return "Wrong encrypted message or wrong password. ";
		}
		return list.get(0).getActual();
		
	}
	
}
