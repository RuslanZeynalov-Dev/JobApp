package az.edu.itbrains.job.controllers;

import az.edu.itbrains.job.dtos.contact.ContactEmailSendDto;
import az.edu.itbrains.job.services.abstracts.ContactService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class ContactController {
    private final ContactService contactService;

    @GetMapping("/contact")
    public String contact(){
        return "contact";
    }

    @PostMapping("/contact")
    public String contact(ContactEmailSendDto contactEmailSendDto){
        boolean success;
        int i=0;
        do {
            success=contactService.sendContactMessage(contactEmailSendDto);
        }while (!success && i++<3);

        System.out.println("STATUS SENDED:"+success);
        return "redirect:/";
    }

}
