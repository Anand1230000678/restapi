package com.example.BFCProject.model;

import jakarta.persistence.Entity;
import org.springframework.stereotype.Component;

public class PersoneDTO {

    private long ptid;
    private String namess;
    private String mobile;
    private String gender;
    private String roles;
    private String bid;
    private String fid;
    private String cid;

    public long getPtid() {
        return ptid;
    }

    public void setPtid(long ptid) {
        this.ptid = ptid;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getRoles() {
        return roles;
    }

    public void setRoles(String roles) {
        this.roles = roles;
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

    public String getNamess() {
        return namess;
    }

    public void setNamess(String namess) {
        this.namess = namess;
    }
}
