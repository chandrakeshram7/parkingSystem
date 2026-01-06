package com.example.auditing.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.engine.internal.Cascade;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Slot {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long slotId;

    private Boolean isAvailable = true;

    @Pattern(regexp = "[A-E]-\\d{1,}")
    private String slotNo;

    @OneToOne(cascade ={CascadeType.MERGE, CascadeType.PERSIST})  //parent
    @JoinColumn(name = "ticket_id")
    private Ticket ticket;

    private String slotDirection;

}
