package com.example.auditing.controllers;

import com.example.auditing.advices.APIResponse;
import com.example.auditing.dto.TicketDTO;
import com.example.auditing.services.TicketService;
import jakarta.validation.Valid;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1")
@RequiredArgsConstructor
@Data
public class TicketController {

    private final TicketService ticketService;


    @PostMapping("/tickets")
    public APIResponse<?> generateTicket(@Valid @RequestBody TicketDTO ticketDTO){
        return new APIResponse<>(ticketService.generateTicket(ticketDTO));
    }

    @GetMapping("/tickets")
    public APIResponse<?> getAllTickets(@RequestParam(required = false) Boolean less, @RequestParam(required = false) Boolean inactive, @RequestParam(required = false) Integer pageNumber, @RequestParam(required = false) String field){
        if(less!= null && less==true){
            return new APIResponse<>(ticketService.getAllTicksImp(pageNumber, field));
        }
        if(inactive != null && inactive==true){
            return new APIResponse<>(ticketService.getAllTicketsWithSlotNull(pageNumber, field));
        }
        else if(inactive != null && inactive == false){
            return new APIResponse<>(ticketService.getAllTicketsWithSlotNotNull(pageNumber, field));
        }

        return new APIResponse<>(ticketService.getAllTick(pageNumber, field));

    }

    @GetMapping("/tickets/{vehicleNumber}")
    public APIResponse<?> getTicketByVehicleNumber(@PathVariable String vehicleNumber){
        return new APIResponse<>(ticketService.findByVehicleNumber(vehicleNumber));
    }


    @GetMapping("/ticket/checkout")
    public APIResponse<?> checkOutVehicle(@RequestParam(required = true) Long id, @RequestParam(required = true) Boolean is_sucess){
        return new APIResponse<>(ticketService.checkoutVehicle(id, is_sucess));
    }



    @DeleteMapping("/tickets/delete_all")
    public APIResponse<?> deleteAllTickets(@RequestParam(required = false) Boolean inactive){
        if(inactive!=null && inactive==true){
            ticketService.deleteAllInActive();
        }

        return new APIResponse<>(ticketService.deleteAllTickets());
    }






}
