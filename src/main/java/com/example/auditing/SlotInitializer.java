package com.example.auditing;

import com.example.auditing.entities.Slot;
import com.example.auditing.repositories.SlotRepository;
import lombok.Data;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class SlotInitializer implements CommandLineRunner {
    private final Integer SLOT_CAPACITY = 125;
    private final SlotRepository slotRepository;
    public SlotInitializer(SlotRepository slotRepository){
        this.slotRepository = slotRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if(slotRepository.count() == 0) {
//            for (int i = 1; i <= SLOT_CAPACITY; i++) {
//                Slot slot = new Slot();
//                slot.setSlotNo("S-"+(i+1));
//                slotRepository.save(slot);
//            }
            char ch = 'A';
            for(int i=1;i<=5;i++){
                for(int j=1;j<=25;j++){
                    Slot slot = new Slot();
                    slot.setSlotNo(ch+"-"+j);
                    switch(ch)
                    {
                        case 'A':
                            slot.setSlotDirection("Take first left to reach Block A");
                            break;
                        case 'B':
                            slot.setSlotDirection("Take second left to reach Block B");
                            break;
                        case 'C':
                            slot.setSlotDirection("Take third left to reach Block C");
                            break;
                        case 'D':
                            slot.setSlotDirection("Take first right to reach Block D");
                            break;
                        case 'E':
                            slot.setSlotDirection("Take second right to reach Block E");
                            break;
                    }

                    slotRepository.save(slot);
                }
                ch++;
            }

        }
    }
}
