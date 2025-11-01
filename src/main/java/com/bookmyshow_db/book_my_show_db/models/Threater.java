package com.bookmyshow_db.book_my_show_db.models;


import jakarta.persistence.*;

import java.util.UUID;

@Entity
public class Threater
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    UUID id;
    @ManyToOne
    AppUser owner;
   String address;
   @Column(unique = true)
   Long threaterHelpline;


    public Threater() {
    }

    public Threater(UUID id) {
        this.id = id;
    }

    public Threater(AppUser owner) {
        this.owner = owner;
    }

    public Threater(String address) {
        this.address = address;
    }

    public Threater(Long threaterHelpline) {
        this.threaterHelpline = threaterHelpline;
    }


    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }


    public AppUser getOwner() {
        return owner;
    }

    public void setOwner(AppUser owner) {
        this.owner = owner;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }


    public Long getThreaterHelpline() {
        return threaterHelpline;
    }

    public void setThreaterHelpline(Long threaterHelpline) {
        this.threaterHelpline = threaterHelpline;
    }
}
