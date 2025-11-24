package com.example.BFCProject.model;

public class PersonUpdateDTO {

    private String namess;

    private String mobile;

    private String gender;
    private String roles;
    private String bid;
    private String fid;
    private String cid;


    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getRoles() {
        return roles;
    }

    public void setRoles(String role) {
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

    public String getNamess() { return namess; }
    public void setNamess(String namess) { this.namess = namess; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }
}


