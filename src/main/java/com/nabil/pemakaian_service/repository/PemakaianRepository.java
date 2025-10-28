package com.nabil.pemakaian_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nabil.pemakaian_service.model.Pemakaian;

@Repository
public interface PemakaianRepository extends JpaRepository<Pemakaian, Long> {

}
