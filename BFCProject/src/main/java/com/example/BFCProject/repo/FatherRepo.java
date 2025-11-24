package com.example.BFCProject.repo;

import com.example.BFCProject.model.FatherEnt;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FatherRepo extends JpaRepository<FatherEnt,String> {
    List<FatherEnt> findByBid(String bid);
}
