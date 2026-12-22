package com.akib.DemoRestRepo;

import java.util.List;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("alien")
public class AlienResource {
	
	AlienRepository repo = new AlienRepository();
	
	@GET
	@Produces(MediaType.APPLICATION_XML)
	public List<Alien> getAliens(){
		return repo.getAliensFromRepo();
	}
	
	@POST
	@Path("addalien")
	public Alien addAlien(Alien a) {
		System.out.println(a);
		
		repo.addAlien(a);
		
		return a;
	}
}
