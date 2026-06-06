package com.istidata.kendaraan.service;

import com.istidata.kendaraan.entity.Kendaraan;
import com.istidata.kendaraan.repository.KendaraanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class KendaraanService {

    @Autowired
    private KendaraanRepository repository;

    public List<Kendaraan> getAll(String noRegistrasi, String namaPemilik) {
        if (noRegistrasi != null || namaPemilik != null) {
            String reg = noRegistrasi != null ? noRegistrasi : "";
            String nama = namaPemilik != null ? namaPemilik : "";
            return repository.findByNoRegistrasiContainingIgnoreCaseAndNamaPemilikContainingIgnoreCase(reg, nama);
        }
        return repository.findAll();
    }

    public Optional<Kendaraan> getById(String id) {
        return repository.findById(id);
    }

    public Kendaraan save(Kendaraan kendaraan) {
        return repository.save(kendaraan);
    }

    public void delete(String id) {
        repository.deleteById(id);
    }
}
