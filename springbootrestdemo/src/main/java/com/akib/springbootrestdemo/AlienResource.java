package com.akib.springbootrestdemo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AlienResource {
	
	@RequestMapping("aliens")
	public List<Alien> getAliens(){
		List<Alien> alien  = new ArrayList<>();
		
		Alien a = new Alien();
		a.setId(1);
		a.setName("Akib");
		a.setPoints(30);
		
		Alien a1 = new Alien();
		a1.setId(2);
		a1.setName("John");
		a1.setPoints(40);
		
		alien.add(a);
		alien.add(a1);
		
		return alien;
	}
}
