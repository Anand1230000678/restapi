package com.example.BFCProject.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "child")
public class ChildEnt{
@Id
@Column(name = "cid")
   String cCid;
   @Column(name = "name")
    String cName;
   @Column(name = "fid")
    String fid;

    public ChildEnt() {
    }

    public ChildEnt(String cCid, String cName, String fid) {
        this.cCid = cCid;
        this.cName = cName;
        this.fid = fid;
    }

    public String getcCid() {
        return cCid;
    }

    public void setcCid(String cCid) {
        this.cCid = cCid;
    }

    public String getcName() {
        return cName;
    }

    public void setcName(String cName) {
        this.cName = cName;
    }

    public String getFid() {
        return fid;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }
}
