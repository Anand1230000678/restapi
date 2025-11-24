package com.example.BFCProject.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "father")
public class FatherEnt {

    @Id
    @Column(name = "fid" ,nullable = false,length = 255)
    String fid;

    @Column(name = "name")
    String fName;

    @Column(name = "bid")
    String bid;

    public FatherEnt() {
    }

    public FatherEnt(String fid, String fName, String bid) {
        this.fid = fid;
        this.fName = fName;
        this.bid = bid;
    }

    public String getfFid() {
        return fid;
    }

    public void setfFid(String fFid) {
        this.fid = fFid;
    }

    public String getfName() {
        return fName;
    }

    public void setfName(String fName) {
        this.fName = fName;
    }

    public String getFid() {
        return fid;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public String getBid() {
        return bid;
    }

    public void setBid(String bid) {
        this.bid = bid;
    }


}
