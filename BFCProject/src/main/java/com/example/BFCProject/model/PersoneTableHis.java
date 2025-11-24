package com.example.BFCProject.model;

import jakarta.persistence.*;

@Entity
@Table(name = "person_his")
public class PersoneTableHis {
@Id
    private  long pthid;
    @Column(name = "ptid")
    private long  ptid;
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

    @Column(name = "updated_at")
    private String updated_at;

    public String getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(String updated_at) {
        this.updated_at = updated_at;
    }

    public int getFlag() {
        return flag;
    }

    public void setFlag(int flag) {
        this.flag = flag;
    }

    public long getPthid() {
        return pthid;
    }

    public void setPthid(long pthid) {
        this.pthid = pthid;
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
