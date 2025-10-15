package com.jihed.accessoires.RESTcontrollers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.jihed.accessoires.entities.Marque;
import com.jihed.accessoires.repos.MarqueRepository;

@RestController
@RequestMapping("/api/mar")
@CrossOrigin("*")
public class MarqueRESTController {

	@Autowired
	MarqueRepository marqueRepository;

	@RequestMapping(method = RequestMethod.GET)
	public List<Marque> getAllMarques() {
		return marqueRepository.findAll();
	}

	@RequestMapping(value = "/{id}", method = RequestMethod.GET)
	public Marque getMarqueById(@PathVariable("id") Long id) {
		return marqueRepository.findById(id).get();
	}
	 @PostMapping
	    public Marque createMarque(@RequestBody Marque marque) {
	        return marqueRepository.save(marque);
	    }

	    // ✅ PUT for updating an existing marque
	    @PutMapping("/{id}")
	    public ResponseEntity<Marque> updateMarque(@PathVariable("id") Long id, @RequestBody Marque updatedMarque) {
	        Optional<Marque> optionalMarque = marqueRepository.findById(id);
	        if (optionalMarque.isPresent()) {
	            Marque existing = optionalMarque.get();
	            existing.setNomMar(updatedMarque.getNomMar());
	            // Add other setters if needed
	            return ResponseEntity.ok(marqueRepository.save(existing));
	        } else {
	            return ResponseEntity.notFound().build();
	        }
	    }
}