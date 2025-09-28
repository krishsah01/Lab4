package com.sahkr.lab4;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Profiles {
    @Id
    private Long id;

    @OneToOne
    @JoinColumn(name = "id" )
    @MapsId
    private Users user;

    @Column(name = "bio", nullable = true)
    private String bio;

    @Column(name = "phone_number", nullable = true)
    private String phoneNumber;

    @Column(name = "date_of_birth", nullable = true)
    private LocalDate dateOfBirth;

    @Column(name = "loyality_points", nullable = true, columnDefinition = "INT UNSIGNED DEFAULT 0")
    private Integer loyalityPoints;
}
