package com.example.BFCProject.model;

import jakarta.persistence.*;

@Entity
@Table(name = "baba")
public class BabaEnt {
    @Id
    @Column(name = "bid" ,nullable = false , length = 255)
    String bidId;
    @Column(name = "names")
    String bnames;

    public BabaEnt() {

    }

    public BabaEnt(String bidId, String bnames) {
        this.bidId = bidId;
       this.bnames = bnames;
    }

    public String getBidId() {
        return bidId;
    }

    public void setBidId(String bidId) {
        this.bidId = bidId;
    }

    public String getBnames() {
        return bnames;
    }

    public void setBnames(String bnames) {
        bnames = bnames;
    }
}
