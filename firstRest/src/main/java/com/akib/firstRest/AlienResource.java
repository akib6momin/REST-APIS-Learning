package com.akib.firstRest;


import jakarta.ws.rs.GET;

import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("aliens")
public class AlienResource {
	
	@GET
	@Produces(MediaType.APPLICATION_XML)
	public Alien getAliens(){
		
		System.out.println("Call for Alien Resources");
		Alien a1 = new Alien();
		a1.setName("Akib");
		a1.setPoints(200);
		
		
		return a1;
	}
	
}
