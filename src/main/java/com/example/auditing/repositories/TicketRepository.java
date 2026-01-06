package com.example.auditing.repositories;

import com.example.auditing.dto.TicketDTOImp;
import com.example.auditing.entities.Ticket;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    public List<Ticket> findBySlotIsNull(Pageable pageable);
    public List<Ticket> findBySlotIsNull();
    public List<Ticket> findBySlotIsNotNull(Pageable pageable);
    public List<Ticket> findBySlotIsNotNull();
    @Query("select new com.example.auditing.dto.TicketDTOImp(t.ticketId, t.vehicleNumber, t.slotNo) from Ticket t")
    public List<TicketDTOImp> getAllTicketsImp(Pageable pageable);

    @Query("select new com.example.auditing.dto.TicketDTOImp(t.ticketId, t.vehicleNumber, t.slotNo) from Ticket t")
    public List<TicketDTOImp> getAllTicketsImp();

    public Optional<Ticket> findByVehicleNumber(String vehicleNumber);
}
