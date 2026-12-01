package com.example.tripease.Repository;

import com.example.tripease.entity.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface driverRepository extends JpaRepository<Driver,Integer> {
}
