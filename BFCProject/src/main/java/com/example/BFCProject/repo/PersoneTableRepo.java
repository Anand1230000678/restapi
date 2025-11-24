package com.example.BFCProject.repo;

import com.example.BFCProject.model.PersonTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface PersoneTableRepo extends JpaRepository<PersonTable,Long> {

}
