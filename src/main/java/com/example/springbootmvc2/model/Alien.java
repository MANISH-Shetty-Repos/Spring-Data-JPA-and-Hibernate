package com.example.springbootmvc2.model;

import jakarta.persistence.*;

@Entity
public class Alien {
    @Id
    private int aid;
    private String aname;

    public Alien() {

    }

    public Alien(String aname, int aid) {
        this.aname = aname;
        this.aid = aid;
    }



    public String getAname() {
        return aname;
    }

    public void setAname(String aname) {
        this.aname = aname;
    }

    public int getAid() {
        return aid;
    }

    public void setAid(int aid) {
        this.aid = aid;
    }

    @Override
    public String toString() {
        return "Alien{" +
                "aid=" + aid +
                ", aname='" + aname + '\'' +
                '}';
    }
}
