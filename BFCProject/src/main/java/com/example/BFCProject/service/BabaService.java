package com.example.BFCProject.service;

import com.example.BFCProject.repo.BabaEntRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class BabaService {

    @Autowired
    BabaEntRepo babaEntRepo;


    public List<Map<String, String>> getBabas() {
        return babaEntRepo.findAll().stream()
                .map(b -> Map.of("id", b.getBidId(), "name", b.getBnames()))
                .toList();
    }

}

