package com.example.BFCProject.controller;

import com.example.BFCProject.model.PersonTable;
import com.example.BFCProject.model.PersonUpdateDTO;
import com.example.BFCProject.model.PersoneDTO;
import com.example.BFCProject.repo.ChildEntRepo;
import com.example.BFCProject.repo.FatherRepo;
import com.example.BFCProject.service.BabaService;
import com.example.BFCProject.service.PersonesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.Map;

@RestController
public class BabaEntController {
    @Autowired
    BabaService babaService;

    @Autowired
    FatherRepo fatherRepo;

    @Autowired
    ChildEntRepo childEntRepo;

    @Autowired
    PersonesService personesService;

    @GetMapping("/baba")
    public List<Map<String, String>> findBabaa(){
        return babaService.getBabas();
    }
    @GetMapping("/fathers/{bid}")
    public List<Map<String, String>> getFathersByBid(@PathVariable String bid) {
        return fatherRepo.findByBid(bid).stream()
                .map(f -> Map.of("id", f.getFid(), "name", f.getfName()))
                .toList();
    }

    @GetMapping("/children/{fid}")
    public List<Map<String, String>> getChildrenByFid(@PathVariable String fid) {
        return childEntRepo.findByFid(fid).stream()
                .map(c -> Map.of("id", c.getcCid(), "name", c.getcName()))
                .toList();
    }


    @PostMapping("/save")
    public PersonTable savePerson(@RequestBody PersoneDTO dto) {
        return personesService.savePerson(dto);
    }

    @PutMapping("/update/{ptid}")
    public PersonTable updatePerson(@PathVariable long ptid, @RequestBody PersonUpdateDTO dto) {
        return personesService.updatePerson(ptid, dto);
    }

@GetMapping("/apis/{ptid}")
    public PersonTable getById(@PathVariable ("ptid") Long ptid){
        return personesService.getById(ptid);
}

@GetMapping("/getall")
    public List<PersonTable> getallPerson(){
        return personesService.getallId();
}


    @GetMapping("/export/pdf")
    public ResponseEntity<byte[]> exportPdf() {
        ByteArrayInputStream bis = personesService.exportPersonsToPdf();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=persons_report.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(bis.readAllBytes());
    }


}
