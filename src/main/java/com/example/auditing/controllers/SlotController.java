package com.example.auditing.controllers;

import com.example.auditing.advices.APIResponse;
import com.example.auditing.services.SlotService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Pageable;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class SlotController {
    private final SlotService slotService;

    @GetMapping("/slots")
    public APIResponse<?> getAllSlots(@RequestParam(required = false) Boolean is_empty, @RequestParam(required = false) Integer pageNumber, @RequestParam(required = false) String sortBy){
        if(is_empty!= null && is_empty==true){
            return new APIResponse<>(slotService.getAllEmptySlots(pageNumber, sortBy));
        }
        else if(is_empty!=null && is_empty==false){
            return new APIResponse<>(slotService.getAllFilledSlots(pageNumber, sortBy));
        }
        return new APIResponse<>(slotService.getAllSlts(pageNumber, sortBy));
    }

    @GetMapping("/slots/{slotNo}")
    public APIResponse<?> getSlotById(@PathVariable String slotNo){
        return new APIResponse<>(slotService.getSlotBySlotNo(slotNo));
    }


}
