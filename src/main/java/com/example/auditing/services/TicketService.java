package com.example.auditing.services;

import com.example.auditing.dto.TicketDTO;
import com.example.auditing.dto.TicketDTOImp;
import com.example.auditing.entities.Slot;
import com.example.auditing.entities.Ticket;
import com.example.auditing.exceptions.AlreadyCheckedOutException;
import com.example.auditing.exceptions.NoSlotsAvailableException;
import com.example.auditing.repositories.SlotRepository;
import com.example.auditing.repositories.TicketRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class TicketService {
    private final Integer SLOT_CAPACITY = 5 ;
    private final Double parkingFees = 50.0;
    private final TicketRepository ticketRepository;
    private final SlotRepository slotRepository;
    private final ModelMapper mapper;

    @Transactional
    public Long generateTicket(TicketDTO ticketDTO){
        Ticket ticket = new Ticket();
        List<Slot> slots = slotRepository.findAll();
        for(Slot slot : slots){
            if(slot.getIsAvailable()){
                ticket.setSlot(slot);
                ticket.setSlotNo(slot.getSlotNo());
                ticket.setSlotDirection(slot.getSlotDirection());
                break;
            }
        }
        if(ticket.getSlot() == null){
            throw new NoSlotsAvailableException("No slots available for parking");
        }
        ticket.setVehicleNumber(ticketDTO.getVehicleNumber());  //Preparing the ticket
        ticket.setEntryTime(LocalDateTime.now());   //Setting the entry time
        ticket.getSlot().setIsAvailable(false);   //Fill the slot
        ticket.getSlot().setTicket(ticket);
        Ticket saved = ticketRepository.save(ticket);
        return saved.getTicketId();

    }

    public Double getParkingFeesAmount(LocalDateTime entry, LocalDateTime exit){
        if(exit.isBefore(entry)){
            throw new RuntimeException("Exit cannot be before entry");
        }
        long parkingMinutes = Duration.between(entry, exit).toMinutes();
        if(parkingMinutes ==0 ){
            return 50.0; //Minimum will be one hour
        }
        return (Math.ceil(parkingMinutes/60.0)) * 50;
    }

    public Boolean doPayment(Double parkingFees, boolean success){
        if(success) {
            return true;
        } //Mocking the payment method and assuming it to be successful
        return false;
    }

    @Transactional
    public Map<String, HttpStatus> checkoutVehicle(Long ticketId, boolean success){
        Ticket ticket = ticketRepository.findById(ticketId).orElseThrow(()-> new NoSuchElementException("Ticket with provided id does not exist"));
        if(ticket.getSlot() == null){
            throw new AlreadyCheckedOutException("Vehicle is already checked out");
        }
        ticket.setExitTime(LocalDateTime.now());
        ticket.setParkingFees(getParkingFeesAmount(ticket.getEntryTime(), ticket.getExitTime()));
        if(doPayment(ticket.getParkingFees(), success)){
            ticket.setSlotNo(null);
            ticket.setSlotDirection(null);
            Slot slot = ticket.getSlot();
            slot.setIsAvailable(true);
            slot.setTicket(null);
            ticket.setSlot(null);
            return Map.of("Ticket closed", HttpStatus.ACCEPTED);
        }

        ticket.setExitTime(null);
        ticket.setParkingFees(null);

        return Map.of("Ticket closed", HttpStatus.NOT_ACCEPTABLE);

    }
    private TicketDTO customMapper(Ticket ticket){
        TicketDTO ticketDTO = new TicketDTO();
        ticketDTO.setTicketId(ticket.getTicketId());
        ticketDTO.setEntryTime(ticket.getEntryTime());
        ticketDTO.setExitTime(ticket.getExitTime());
        ticketDTO.setVehicleNumber(ticket.getVehicleNumber());
        ticketDTO.setParkingFees(ticket.getParkingFees());
        if(ticket.getSlot() == null){
            ticketDTO.setSlotId(null);
            ticketDTO.setSlotNo(null);
            ticketDTO.setSlotDirection(null);
        }
        else {
            ticketDTO.setSlotId(ticket.getSlot().getSlotId());
            ticketDTO.setSlotNo(ticket.getSlotNo());
            ticketDTO.setSlotDirection(ticket.getSlotDirection());
        }
        return ticketDTO;
    }

    public List<TicketDTO> getAllTick(Integer pageNumber, String field) {
        List<Ticket> tickets = new ArrayList<>();
        if(!(pageNumber == null && field==null)){
            Pageable pageable = PageRequest.of(pageNumber, 5, Sort.by(field));
            tickets= ticketRepository.findAll(pageable).stream().toList();
        }
        else tickets  = ticketRepository.findAll();
        List<TicketDTO> ticketDTOS = new ArrayList<>();
        for(Ticket ticket : tickets){
            TicketDTO ticketDTO = customMapper(ticket);
            ticketDTOS.add(ticketDTO);
        }
        return ticketDTOS;
    }


    public List<TicketDTO> getAllTicketsWithSlotNotNull(Integer pageNumber, String field){
        List<Ticket> tickets = new ArrayList<>();
        if(!(pageNumber==null && field==null)){
            tickets = ticketRepository.findBySlotIsNotNull(PageRequest.of(pageNumber, 5, Sort.by(field))).stream().toList();
        }
        else tickets = ticketRepository.findBySlotIsNotNull();
        List<TicketDTO> ticketDTOS = new ArrayList<>();
        for(Ticket ticket : tickets){
            TicketDTO ticketDTO = customMapper(ticket);
            ticketDTOS.add(ticketDTO);
        }
        return ticketDTOS;
    }


    public List<TicketDTO> getAllTicketsWithSlotNull(Integer pageNumber, String field){
        List<Ticket> tickets = new ArrayList<>();
        if(!(pageNumber==null && field==null) ){
            tickets = ticketRepository.findBySlotIsNull(PageRequest.of(pageNumber, 5, Sort.by(field))).stream().toList();
        }
        else tickets = ticketRepository.findBySlotIsNull();
        List<TicketDTO> ticketDTOS = new ArrayList<>();
        for(Ticket ticket : tickets){
            TicketDTO ticketDTO = customMapper(ticket);
            ticketDTOS.add(ticketDTO);
        }
        return ticketDTOS;
    }

    @Transactional
    public String deleteAllTickets(){
        List<Ticket> tickets = ticketRepository.findAll();
        for(Ticket ticket : tickets){

            Slot slot = ticket.getSlot();
            if(slot == null) continue;
            slot.setIsAvailable(true);
            slot.setTicket(null);

        }
        ticketRepository.deleteAll();
        return "All tickets deleted sucessfully";
    }

    @Transactional
    public String deleteAllInActive(){
        List<Ticket> tickets = ticketRepository.findAll().stream()
                .filter(ticket -> ticket.getSlot() == null)
                .toList();
        ticketRepository.deleteAll(tickets);

        return "All inactive tickets deleted sucessfully";
    }

    public List<TicketDTOImp> getAllTicksImp(Integer pageNumber, String field){
        if(pageNumber == null && field==null){
            return ticketRepository.getAllTicketsImp();
        }
        return ticketRepository.getAllTicketsImp(PageRequest.of(pageNumber, 5, Sort.by(field))).stream().toList();
    }


    public TicketDTO findByVehicleNumber(String vehicleNumber) {
        Ticket ticket = ticketRepository.findByVehicleNumber(vehicleNumber).orElseThrow(()-> new NoSuchElementException("No vehicle with provided vehicle number exists"));
        TicketDTO ticketDTO = customMapper(ticket);
        return ticketDTO;
    }


}
