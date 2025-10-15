package com.jihed.accessoires.RESTcontrollers;

import java.util.List;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.jihed.accessoires.dto.AccessoireDTO;
import com.jihed.accessoires.entities.Accessoire;
import com.jihed.accessoires.service.AccessoireService;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api")
public class AccessoireRESTController {

	@Autowired
	AccessoireService accessoireService;
	
	@RequestMapping(path="all", method=RequestMethod.GET)
	public List<AccessoireDTO> getAllAccessoire(){
		return accessoireService.getAllAccessoire();
	}
	
	@RequestMapping(value="/getbyid/{id}",method = RequestMethod.GET) 
	//@GetMapping("/getbyid/{id}")
	public AccessoireDTO getAccessoireById(@PathVariable("id") Long id)
	{  
		return accessoireService.getAccessoire(id); 
	} 
	
	@RequestMapping(value="/addaccess",method = RequestMethod.POST) 
	//@PostMapping("/addaccess")
	@PreAuthorize("hasAuthority('ADMIN')")
	public AccessoireDTO createAccessoire(@RequestBody AccessoireDTO accessoireDTO) 
	{ 
		return accessoireService.saveAccessoire(accessoireDTO); 
	} 
	
	@RequestMapping(value="/updateaccess",method = RequestMethod.PUT) 
	public AccessoireDTO updateAccessoire(@RequestBody AccessoireDTO accessoireDTO) { 
	return accessoireService.updateAccessoire(accessoireDTO); 
	} 
	
	@RequestMapping(value="/delaccess/{id}",method = RequestMethod.DELETE) 
	public void deleteAccessoire(@PathVariable("id") Long id) 
	{ 
		accessoireService.deleteAccessoireById(id); 
	} 
	
	@RequestMapping(value="/accessmar/{idMar}",method = RequestMethod.GET) 
	public List<Accessoire> getAccessoireByMarId(@PathVariable("idMar") Long idMar) { 
	return accessoireService.findByMarqueIdMar(idMar); 
	}
	
	@RequestMapping(value="/accessByName/{nom}",method = RequestMethod.GET) 
	 public List<Accessoire> findByNomAccessoireContains(@PathVariable("nom") String nom) { 
	  return accessoireService.findByNomAccessContains(nom); 
	 }
	
	@GetMapping("/auth")
	Authentication getAuth(Authentication auth)
	{
	return auth;
	}

	
}
