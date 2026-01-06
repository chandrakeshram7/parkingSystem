package com.example.auditing.repositories;

import com.example.auditing.entities.Slot;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SlotRepository extends JpaRepository<Slot, Long>{
    public Optional<Slot> findBySlotNo(String slotNo);
    public List<Slot> findByTicketIsNull(Pageable pageable);
    public List<Slot> findByTicketIsNull();
    public List<Slot> findByTicketIsNotNull(Pageable pageable);
    public List<Slot> findByTicketIsNotNull();
}
