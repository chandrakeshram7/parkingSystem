package com.example.auditing.dto;

import com.example.auditing.entities.Slot;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TicketDTO {

    private Long ticketId;

    @NotBlank(message = "Vehicle number is required field")
    @Pattern(regexp = "^[A-Z]{2}[0-9]{2}-[A-Z]{2}-\\d{4}$", message = "Please follow the format XX00-XX-0000")
    private String vehicleNumber;

    private LocalDateTime entryTime;

    private LocalDateTime exitTime;

    private String slotNo;

    private Long slotId;   //Mapping (Slot is owning side and ticket is inverse side)

    private Double parkingFees;

    private String slotDirection ;
}
