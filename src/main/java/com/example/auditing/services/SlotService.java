package com.example.auditing.services;

import com.example.auditing.dto.SlotDTO;
import com.example.auditing.entities.Slot;
import com.example.auditing.repositories.SlotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class SlotService {
    private final SlotRepository slotRepository;
    public List<SlotDTO> getAllSlts(Integer pageNumber, String field) {
        List<Slot> slots = new ArrayList<>();
        if(!(pageNumber == null || field == null)){
            Pageable pageable = PageRequest.of(pageNumber, 5, Sort.by(field));
            slots = slotRepository.findAll(pageable).stream().toList();
        }
        else slots = slotRepository.findAll();
        List<SlotDTO> slotDTOS = new ArrayList<>();
        for(Slot slot : slots){
            SlotDTO slotDTO = customMapper(slot);
            slotDTOS.add(slotDTO);
        }
        return slotDTOS;

    }

    //Internal method (Private)
    private SlotDTO customMapper(Slot slot){
        SlotDTO slotDTO = new SlotDTO();
        slotDTO.setSlotId(slot.getSlotId());
        slotDTO.setIsAvailable(slot.getIsAvailable());
        slotDTO.setSlotNo(slot.getSlotNo());
        slotDTO.setSlotDirection(slot.getSlotDirection());
        if(slot.getTicket()==null){
            slotDTO.setTicketId(null);
        }
        else slotDTO.setTicketId(slot.getTicket().getTicketId());
        slotDTO.setSlotId(slot.getSlotId());
        return slotDTO;
    }

    public SlotDTO getSlotBySlotNo(String slotNo){
        Slot slot = slotRepository.findBySlotNo(slotNo).orElseThrow(()-> new NoSuchElementException("No such slot with slot number present"));
        return customMapper(slot);
    }

    public List<SlotDTO> getAllEmptySlots(Integer pageNumber ,  String field){
        List<Slot> slots = new ArrayList<>();
        if(!(pageNumber==null || field == null)){
            Pageable pageable = PageRequest.of(pageNumber, 5, Sort.by(field));
            slots= slotRepository.findByTicketIsNull(pageable);
        }
        else slots = slotRepository.findByTicketIsNull();

        List<SlotDTO> slotDTOS = new ArrayList<>();
        for(Slot slot : slots){
            slotDTOS.add(customMapper(slot));
        }
        return slotDTOS;
    }

    public List<SlotDTO> getAllFilledSlots(Integer pageNumber, String field){
        List<Slot> slots = new ArrayList<>();
        if(!(pageNumber == null || field == null)) {
            Pageable pageable = PageRequest.of(pageNumber, 5, Sort.by(field));
            slots = slotRepository.findByTicketIsNotNull(pageable);
        }
        else slots = slotRepository.findByTicketIsNotNull();
        List<SlotDTO> slotDTOS = new ArrayList<>();
        for(Slot slot : slots){
            slotDTOS.add(customMapper(slot));
        }
        return slotDTOS;
    }


}
