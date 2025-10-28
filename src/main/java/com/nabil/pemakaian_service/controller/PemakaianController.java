package com.nabil.pemakaian_service.controller;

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

import com.nabil.pemakaian_service.model.Pemakaian;
import com.nabil.pemakaian_service.service.PemakaianService;

@RestController
@RequestMapping("/api/pemakaian")
public class PemakaianController {
    @Autowired
    private PemakaianService pemakaianService;

    @GetMapping
    public List<Pemakaian> getAllPemakaians() {
        return pemakaianService.getAllPemakaians();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pemakaian> getPemakaianById(@PathVariable Long id) {
        Pemakaian pemakaian = pemakaianService.getPemakaianById(id);
        return pemakaian != null ? ResponseEntity.ok(pemakaian) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public Pemakaian createPemakaian(@RequestBody Pemakaian pemakaian) {
        return pemakaianService.createPemakaian(pemakaian);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pemakaian> updatePemakaian(@PathVariable Long id, @RequestBody Pemakaian pemakaianDetails) {
        try {
            Pemakaian updatedPemakaian = pemakaianService.updatePemakaian(id, pemakaianDetails);
            return ResponseEntity.ok(updatedPemakaian);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePemakaian(@PathVariable Long id) {
        pemakaianService.deletePemakaian(id);
        return ResponseEntity.ok().build();
    }
}