
package com.findit.finditt.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "claims")
public class Claim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long itemId;

    private String claimantEmail;

    private String message;

    private String status = "PENDING";

    private LocalDateTime createdAt = LocalDateTime.now();
}
