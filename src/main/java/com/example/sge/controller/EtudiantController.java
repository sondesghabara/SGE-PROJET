package com.example.sge.controller;

import com.example.sge.model.Etudiant;
import com.example.sge.repository.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/etudiants")
public class EtudiantController {

    @Autowired
    private EtudiantRepository etudiantRepository;

    // GET ALL
    @GetMapping
    public List<Etudiant> getAll() {
        return etudiantRepository.findAll();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Etudiant> getById(@PathVariable Long id) {
        return etudiantRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST
    @PostMapping
    public Etudiant add(@RequestBody Etudiant e) {
        return etudiantRepository.save(e);
    }

    // PUT
    @PutMapping("/{id}")
    public ResponseEntity<Etudiant> update(@PathVariable Long id, @RequestBody Etudiant e) {
        return etudiantRepository.findById(id)
                .map(existing -> {
                    existing.setNom(e.getNom());
                    existing.setPrenom(e.getPrenom());
                    return ResponseEntity.ok(etudiantRepository.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!etudiantRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        etudiantRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}