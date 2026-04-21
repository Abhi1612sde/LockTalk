package com.service;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.repository.MessageRepository;

@Service
public class EncryptionService {
	
	
	@Autowired
   private MessageRepository messageRepository;
	
	
	public String encrypt() {
		
		String bulk = "qwertyuiopasdfghjklzxcvbnmZXCVBNASDFGHJKLQWERTYUIOPMIIIIUHVCDSZVWSCVBNQWERTYUIOP";
		
		Random r = new Random();
		String result = "";
		
		for(int i = 0 ; i<=15 ;i++ ) {
			
			int idx = r.nextInt(80);
			result = result + bulk.charAt(idx);
		}
		if(messageRepository.existsByEncrypted(result)) {
			return encrypt();
		}
		
		return result ;
	}
}
