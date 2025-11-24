package com.example.BFCProject.repo;

import com.example.BFCProject.model.ChildEnt;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChildEntRepo extends JpaRepository<ChildEnt,String> {
    List<ChildEnt> findByFid(String fid);
}
