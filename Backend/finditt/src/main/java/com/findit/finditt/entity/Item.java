
package com.findit.finditt.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "items")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    private String category;

    private String location;

    private LocalDate date;

    private String status;

    private String imageUrl;

    private String userEmail;

    private LocalDateTime createdAt = LocalDateTime.now();
}
