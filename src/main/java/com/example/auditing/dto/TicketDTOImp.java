package com.example.auditing.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TicketDTOImp {

    private Long ticketId;

    private String vehicleNumber;

    private String slotNumber;
}
