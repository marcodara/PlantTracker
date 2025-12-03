package com.plantTracker.plantTracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.plantTracker.plantTracker.dto.PiantaDTO;
import com.plantTracker.plantTracker.service.PiantaService;

@RestController
@RequestMapping("/piante")
public class PiantaController {
	
	@Autowired
	 private PiantaService piantaService;
	
	    @GetMapping("/{id}")
	    public ResponseEntity<PiantaDTO> getPiantaById(@PathVariable Long id) {
	        return piantaService.getPiantaById(id)
	                .map(ResponseEntity::ok)
	                .orElse(ResponseEntity.notFound().build());
	    }


	    @PostMapping
	    public ResponseEntity<PiantaDTO> createPianta(@RequestBody PiantaDTO dto) {
	        PiantaDTO created = piantaService.createPianta(dto);
	        return ResponseEntity.ok(created);
	    }


	    @PutMapping("/{id}")
	    public ResponseEntity<PiantaDTO> updatePianta(@PathVariable Long id, @RequestBody PiantaDTO dto) {
	        PiantaDTO updated = piantaService.updatePianta(id, dto);
	        if (updated == null) return ResponseEntity.notFound().build();
	        return ResponseEntity.ok(updated);
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deletePianta(@PathVariable Long id) {
	        piantaService.deletePianta(id);
	        return ResponseEntity.noContent().build();
	    }


	    @GetMapping("/utente/{utenteId}")
	    public ResponseEntity<List<PiantaDTO>> getPianteByUtente(@PathVariable Long utenteId) {
	        List<PiantaDTO> piante = piantaService.getPianteByUtente(utenteId);
	        return ResponseEntity.ok(piante);
	    }

}
