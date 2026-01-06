package com.example.auditing.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ticketId;


    @Column(nullable = false, unique = true)
    private String vehicleNumber;


    private LocalDateTime entryTime;

    private LocalDateTime exitTime;

    private String slotNo;

    @OneToOne(mappedBy = "ticket")   //child
    private Slot slot;

    private Double parkingFees;

    private String slotDirection; ;
}
