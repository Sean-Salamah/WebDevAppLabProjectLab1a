package com.example.webdevappprojectlab1a.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="restaraunt")
@Getter
@Setter
@NoArgsConstructor
public class Restaraunt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long restarauntId;

    private String name;
    private int phone;

    @ManyToOne(optional = false)
    @JoinColumn(name = "locationId")
    @JsonBackReference
    private Location location;


}
