package com.example.auditing.dto;

import com.example.auditing.entities.Ticket;
import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SlotDTO {

    private Long slotId;

    private Boolean isAvailable = false;

    private String slotNo;

    private Long ticketId;

    private String slotDirection;
}
