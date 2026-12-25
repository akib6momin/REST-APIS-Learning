package com.akib.DemoRestRepo;

import java.util.List;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("alien")
public class AlienResource {
	
	AlienRepository repo = new AlienRepository();
	
	@GET
	@Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
	public List<Alien> getAliens(){
		return repo.getAliensFromRepo();
	}
	
	@GET
	@Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
	@Path("alienById/{id}")
	public Alien getById(@PathParam("id") int id) {
		return repo.getAlienByID(id);
	}
	
	@POST
	@Path("addalien")
	@Consumes({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
	public Alien addAlien(Alien a) {
		System.out.println(a);
		
		repo.addAlien(a);
		
		return a;
	}
	
	@PUT
	@Path("update")
	@Consumes({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
	public Alien updateAlien(Alien a) {
		System.out.println(a);
		
		if(repo.getAlienByID(a.getId()).getId()==0) {
			repo.addAlien(a);
		}else {
			repo.update(a);
		}
		
		return a;
	}
	
	@DELETE
	@Path("delete/{id}")
	@Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
	public Alien deleteAlien(@PathParam("id") int id) {
		Alien a = repo.getAlienByID(id);
		
		if(a.getId()!=0) {
			repo.delete(id);
		}
		
		return a;
	}
	
}
