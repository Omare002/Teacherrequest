package com.example.teacherequest.model;


import jakarta.persistence.*;
@Entity
public class Anothers {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Long Id;

    private String stateFrom;




    public String getStateFrom() {
        return stateFrom;
    }

    public void setStateFrom(String stateFrom) {
        this.stateFrom = stateFrom;
    }


}
