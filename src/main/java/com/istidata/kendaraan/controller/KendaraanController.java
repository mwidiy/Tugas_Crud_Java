package com.istidata.kendaraan.controller;

import com.istidata.kendaraan.entity.Kendaraan;
import com.istidata.kendaraan.service.KendaraanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/kendaraan")
@CrossOrigin(origins = "*")
public class KendaraanController {

    @Autowired
    private KendaraanService service;

    @GetMapping
    public ResponseEntity<List<Kendaraan>> getAll(
            @RequestParam(required = false) String noRegistrasi,
            @RequestParam(required = false) String namaPemilik) {
        return ResponseEntity.ok(service.getAll(noRegistrasi, namaPemilik));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Kendaraan> getById(@PathVariable String id) {
        Optional<Kendaraan> kendaraan = service.getById(id);
        return kendaraan.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Kendaraan kendaraan) {
        if (service.getById(kendaraan.getNoRegistrasi()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Data dengan No Registrasi tersebut sudah ada!");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(kendaraan));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Kendaraan> update(@PathVariable String id, @RequestBody Kendaraan kendaraan) {
        if (!service.getById(id).isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        kendaraan.setNoRegistrasi(id);
        return ResponseEntity.ok(service.save(kendaraan));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        if (!service.getById(id).isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
