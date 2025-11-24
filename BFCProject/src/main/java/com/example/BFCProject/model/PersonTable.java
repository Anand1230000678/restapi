package com.example.BFCProject.model;

import jakarta.persistence.*;

@Entity
@Table(name = "person_table")
public class PersonTable {
@Id
@GeneratedValue(strategy = GenerationType.AUTO)

    private  long ptid;
    @Column(name = "namess")
    private String namess;
    @Column(name = "mobile")
    private String mobile;
    @Column(name = "roles")
    private String roles;
    @Column(name = "gender")
    private String gender;
    @Column(name = "bid")
    private String bid;
    @Column(name = "fid")
    private String fid;
    @Column(name = "cid")
    private String cid;

    @Column(name = "flag")
    private int flag;

    @Column(name = "createdtimeanddate")
    private String createdtimeanddate;

    public String getCreatedtimeanddate() {
        return createdtimeanddate;
    }

    public void setCreatedtimeanddate(String createdtimeanddate) {
        this.createdtimeanddate = createdtimeanddate;
    }

    public int getFlag() {
        return flag;
    }

    public void setFlag(int flag) {
        this.flag = flag;
    }

    public long getPtid() {
        return ptid;
    }

    public void setPtid(long ptid) {
        this.ptid = ptid;
    }

    public String getNamess() {
        return namess;
    }

    public void setNamess(String namess) {
        this.namess = namess;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getRoles() {
        return roles;
    }

    public void setRoles(String roles) {
        this.roles = roles;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getBid() {
        return bid;
    }

    public void setBid(String bid) {
        this.bid = bid;
    }

    public String getFid() {
        return fid;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public String getCid() {
        return cid;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }
}
