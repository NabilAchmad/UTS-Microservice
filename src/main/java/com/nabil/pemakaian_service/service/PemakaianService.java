package com.nabil.pemakaian_service.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nabil.pemakaian_service.model.Pemakaian;
import com.nabil.pemakaian_service.repository.PemakaianRepository;

@Service
public class PemakaianService {
    @Autowired
    private PemakaianRepository pemakaianRepository;

    public List<Pemakaian> getAllPemakaians() {
        return pemakaianRepository.findAll();
    }

    public Pemakaian getPemakaianById(Long id) {
        return pemakaianRepository.findById(id).orElse(null);
    }

    public Pemakaian createPemakaian(Pemakaian pemakaian) {
        return pemakaianRepository.save(pemakaian);
    }

    public Pemakaian updatePemakaian(Long id, Pemakaian pemakaianDetails) {
        Pemakaian pemakaian = pemakaianRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pemakaian tidak ditemukan: " + id));

        // pemakaian.setKdTransaksi(kdTransaksi);
        pemakaian.setPelanggan(pemakaianDetails.getPelanggan());
        pemakaian.setMeterbulanini(pemakaianDetails.getMeterbulanini());
        pemakaian.setMeterbulanini(pemakaianDetails.getMeterbulanini());
        pemakaian.setTarif_permeter(pemakaianDetails.getTarif_permeter());

        return pemakaianRepository.save(pemakaian);
    }

    public void deletePemakaian(Long id) {
        pemakaianRepository.deleteById(id);
    }

}
