package com.akib.DemoRestRepo;

import java.util.ArrayList;
import java.util.List;

public class AlienRepository {
	
	List<Alien> aliens = new ArrayList<>();
	
	public AlienRepository() {
		Alien a1 = new Alien();
		a1.setName("Akib");
		a1.setPoints(20);
		a1.setId(1);
		
		Alien a2 = new Alien();
		a2.setId(2);
		a2.setName("Tushar");
		a2.setPoints(40);
		
		aliens.add(a1);
		aliens.add(a2);
	}
	
	public List<Alien> getAliensFromRepo(){
		return aliens;
	}
	
	public Alien getAlienByID(int id) {
		for(Alien a : aliens) {
			if(a.getId() == id) {
				return a;
			}
		}
		
		return null;
	}
	
	public void addAlien(Alien a) {
		aliens.add(a);
	}
}
