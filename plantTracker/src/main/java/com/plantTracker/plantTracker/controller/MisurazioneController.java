package com.plantTracker.plantTracker.controller;

import com.plantTracker.plantTracker.model.MisurazioneEntity;
import com.plantTracker.plantTracker.service.MisurazioneService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/misurazioni")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class MisurazioneController {
    
    private final MisurazioneService misurazioneService;
    
    // GET - Recupera tutte le misurazioni
    @GetMapping
    public ResponseEntity<List<MisurazioneEntity>> getAllMisurazioni() {
        List<MisurazioneEntity> misurazioni = misurazioneService.getAllMisurazioni();
        return ResponseEntity.ok(misurazioni);
    }
    
    // GET - Recupera una misurazione per ID
    @GetMapping("/{id}")
    public ResponseEntity<MisurazioneEntity> getMisurazioneById(@PathVariable Long id) {
        return misurazioneService.getMisurazioneById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    // GET - Recupera misurazioni per pianta
    @GetMapping("/pianta/{piantaId}")
    public ResponseEntity<List<MisurazioneEntity>> getMisurazioniByPianta(@PathVariable Long piantaId) {
        List<MisurazioneEntity> misurazioni = misurazioneService.getMisurazioniByPianta(piantaId);
        return ResponseEntity.ok(misurazioni);
    }
    
    // GET - Recupera le ultime 10 misurazioni per pianta
    @GetMapping("/pianta/{piantaId}/ultime")
    public ResponseEntity<List<MisurazioneEntity>> getUltimeMisurazioni(@PathVariable Long piantaId) {
        List<MisurazioneEntity> misurazioni = misurazioneService.getUltimeMisurazioni(piantaId);
        return ResponseEntity.ok(misurazioni);
    }
    
    // GET - Recupera misurazioni in un range di date
    @GetMapping("/pianta/{piantaId}/range")
    public ResponseEntity<List<MisurazioneEntity>> getMisurazioniByDateRange(
            @PathVariable Long piantaId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        List<MisurazioneEntity> misurazioni = misurazioneService.getMisurazioniByDateRange(piantaId, start, end);
        return ResponseEntity.ok(misurazioni);
    }
    
    // POST - Crea una nuova misurazione
    @PostMapping
    public ResponseEntity<MisurazioneEntity> createMisurazione(@RequestBody MisurazioneEntity misurazione) {
        MisurazioneEntity savedMisurazione = misurazioneService.saveMisurazione(misurazione);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedMisurazione);
    }
    
    // PUT - Aggiorna una misurazione esistente
    @PutMapping("/{id}")
    public ResponseEntity<MisurazioneEntity> updateMisurazione(
            @PathVariable Long id,
            @RequestBody MisurazioneEntity misurazione) {
        return misurazioneService.getMisurazioneById(id)
                .map(existing -> {
                    misurazione.setId(id);
                    MisurazioneEntity updated = misurazioneService.saveMisurazione(misurazione);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    // DELETE - Elimina una misurazione
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMisurazione(@PathVariable Long id) {
        return misurazioneService.getMisurazioneById(id)
                .map(misurazione -> {
                    misurazioneService.deleteMisurazione(id);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}