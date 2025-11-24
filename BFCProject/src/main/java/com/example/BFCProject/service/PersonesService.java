package com.example.BFCProject.service;

import com.example.BFCProject.model.PersonTable;
import com.example.BFCProject.model.PersonUpdateDTO;
import com.example.BFCProject.model.PersoneDTO;
import com.example.BFCProject.model.PersoneTableHis;
import com.example.BFCProject.repo.PersoneTableHisRepo;
import com.example.BFCProject.repo.PersoneTableRepo;
import com.itextpdf.io.source.ByteArrayOutputStream;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.UnitValue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;

import java.util.List;
import java.util.Optional;

@Service
public class PersonesService {

    @Autowired
    PersoneTableRepo personeTableRepo;
    @Autowired
    PersoneTableHisRepo personeTableHis;

    // Save Person
    public PersonTable savePerson(PersoneDTO dto) {
        PersonTable person = new PersonTable();
        person.setNamess(dto.getNamess());
        person.setMobile(dto.getMobile());
        person.setGender(dto.getGender());
        person.setRoles(dto.getRoles());
        person.setBid(dto.getBid());
        person.setFid(dto.getFid());
        person.setCid(dto.getCid());

        return personeTableRepo.save(person);
    }

    // Update Person and save old version to history
    public PersonTable updatePerson(long ptid, PersonUpdateDTO dto) {
        PersonTable person = personeTableRepo.findById(ptid)
                .orElseThrow(() -> new RuntimeException("Person not found with id " + ptid));

        // Save current state to history before update
        PersoneTableHis history = new PersoneTableHis();
        history.setPtid(person.getPtid());
        history.setNamess(person.getNamess());
        history.setMobile(person.getMobile());
        history.setRoles(person.getRoles());
        history.setGender(person.getGender());
        history.setBid(person.getBid());
        history.setFid(person.getFid());
        history.setCid(person.getCid());

        // calculate updateFlag (count how many times updated)
        int count = (int) personeTableHis.findAll().stream()
                .filter(h -> h.getPtid() == person.getPtid()).count();
        history.setFlag(count + 1);

        // optional: if you have updatedAt column in entity

        personeTableHis.save(history);

        // Update main table
        person.setNamess(dto.getNamess());
        person.setMobile(dto.getMobile());
        person.setGender(dto.getGender());
        person.setRoles(dto.getRoles());
        person.setBid(dto.getBid());
        person.setFid(dto.getFid());
        person.setCid(dto.getCid());

        return personeTableRepo.save(person);
    }

    // Get By Id
    public PersonTable getById(Long ptid) {
        Optional<PersonTable> per1 = personeTableRepo.findById(ptid);
        return per1.orElse(null);
    }

    // Get All
    public List<PersonTable> getallId() {
        return personeTableRepo.findAll();
    }

    public ByteArrayInputStream exportPersonsToPdf() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(out);
        PdfDocument pdf = new PdfDocument(writer);
        Document document = new Document(pdf);

        // Title
        document.add(new Paragraph("Person + History Report")
                .setBold()
                .setFontSize(16)
                .setMarginBottom(20));

        // ===== PERSON TABLE =====
        document.add(new Paragraph("Persons").setBold().setFontSize(14).setMarginBottom(10));
        Table personTable = new Table(UnitValue.createPercentArray(new float[]{1, 2, 2, 2, 2, 2, 2, 2, 3, 1}))
                .useAllAvailableWidth();

        personTable.addHeaderCell("Person ID");
        personTable.addHeaderCell("Name");
        personTable.addHeaderCell("Mobile");
        personTable.addHeaderCell("Gender");
        personTable.addHeaderCell("Role");
        personTable.addHeaderCell("Bid");
        personTable.addHeaderCell("Fid");
        personTable.addHeaderCell("Cid");
        personTable.addHeaderCell("Created Time");
        personTable.addHeaderCell("Flag");

        List<PersonTable> persons = personeTableRepo.findAll();
        for (PersonTable p : persons) {
            personTable.addCell(String.valueOf(p.getPtid()));
            personTable.addCell(Optional.ofNullable(p.getNamess()).orElse(""));
            personTable.addCell(Optional.ofNullable(p.getMobile()).orElse(""));
            personTable.addCell(Optional.ofNullable(p.getGender()).orElse(""));
            personTable.addCell(Optional.ofNullable(p.getRoles()).orElse(""));
            personTable.addCell(Optional.ofNullable(p.getBid()).orElse(""));
            personTable.addCell(Optional.ofNullable(p.getFid()).orElse(""));
            personTable.addCell(Optional.ofNullable(p.getCid()).orElse(""));
            personTable.addCell(p.getCreatedtimeanddate() != null ? p.getCreatedtimeanddate().toString() : "");
            personTable.addCell(String.valueOf(p.getFlag()));
        }
        document.add(personTable);

        //HISTORY TABLE---------
        document.add(new Paragraph("\nPerson History").setBold().setFontSize(14).setMarginBottom(10));
        Table hisTable = new Table(UnitValue.createPercentArray(new float[]{1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 1}))
                .useAllAvailableWidth();

        hisTable.addHeaderCell("History ID");
        hisTable.addHeaderCell("Person ID");
        hisTable.addHeaderCell("Name");
        hisTable.addHeaderCell("Mobile");
        hisTable.addHeaderCell("Gender");
        hisTable.addHeaderCell("Role");
        hisTable.addHeaderCell("Bid");
        hisTable.addHeaderCell("Fid");
        hisTable.addHeaderCell("Cid");
        hisTable.addHeaderCell("Updated At");
        hisTable.addHeaderCell("Flag");

        List<PersoneTableHis> history = personeTableHis.findAll();
        for (PersoneTableHis h : history) {
            hisTable.addCell(String.valueOf(h.getPthid()));
            hisTable.addCell(String.valueOf(h.getPtid()));
            hisTable.addCell(Optional.ofNullable(h.getNamess()).orElse(""));
            hisTable.addCell(Optional.ofNullable(h.getMobile()).orElse(""));
            hisTable.addCell(Optional.ofNullable(h.getGender()).orElse(""));
            hisTable.addCell(Optional.ofNullable(h.getRoles()).orElse(""));
            hisTable.addCell(Optional.ofNullable(h.getBid()).orElse(""));
            hisTable.addCell(Optional.ofNullable(h.getFid()).orElse(""));
            hisTable.addCell(Optional.ofNullable(h.getCid()).orElse(""));
            hisTable.addCell(h.getUpdated_at() != null ? h.getUpdated_at().toString() : "");
            hisTable.addCell(String.valueOf(h.getFlag()));
        }
        document.add(hisTable);

        document.close();
        return new ByteArrayInputStream(out.toByteArray());
    }


    // Utility method to avoid null crash
    private String safeString(Object value) {
        return value != null ? value.toString() : "";
    }
}
