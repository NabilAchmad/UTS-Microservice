package com.nabil.pemakaian_service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
// import jakarta.persistence.PrePersist;
// import jakarta.persistence.PreUpdate;
import lombok.Data;

@Data
@Entity
public class Pemakaian {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long kd_transaksi;
    private String pelanggan;
    private double meterbulanini;
    private double meterbulanlalu;
    private String pemakaian;
    private double tarif_permeter;
    private double total;

    public double calculatePemakaian() {
        return this.meterbulanini - this.meterbulanlalu;
    }

    public double calculateTotal() {
        return calculatePemakaian() * this.tarif_permeter;
    }

    @jakarta.persistence.PrePersist
    @jakarta.persistence.PreUpdate
    private void preSave() {
        double pem = calculatePemakaian();
        this.pemakaian = String.valueOf(pem);
        this.total = calculateTotal();
    }

    
    
    
}
