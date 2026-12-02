package com.example.tripease.Repository;

import com.example.tripease.entity.Cab;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CabRepository extends JpaRepository<Cab,Integer> {

    // make a funtino to reutn free cab
    @Query(value="select c from Cab c where c.isAvailable= true order by random() limit 1")
    public Cab getFreeCabRandomly();
}
