package com.example.Web4;

import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;

@Entity
@Data
@Table(name = "Points")
public class Point implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private float x;

    @Column(nullable = false)
    private float y;

    @Column(nullable = false)
    private float r;

    @Column
    private boolean result;

    @Column(nullable = false)
    private String ownerLogin;

    public Point() {}

    public Point(float x, float y, float r, String ownerLogin) {
        this.x = x;
        this.y = y;
        this.r = r;
        this.ownerLogin = ownerLogin;
    }
}