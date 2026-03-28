package az.edu.itbrains.job.services.concretes;

import az.edu.itbrains.job.configuration.Config;
import az.edu.itbrains.job.dtos.contact.ContactEmailSendDto;
import az.edu.itbrains.job.models.Contact;
import az.edu.itbrains.job.repositories.ContactRepository;
import az.edu.itbrains.job.services.abstracts.ContactService;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

@Service
@RequiredArgsConstructor
public class ContactServiceImpl implements ContactService {
    private final ContactRepository contactRepository;
    private final ModelMapper modelMapper;
    private final JavaMailSender javaMailSender;

    @Override
    public boolean sendContactMessage(ContactEmailSendDto contactEmailSendDto) {
        try{
            Contact contact=Contact.builder()
                    .email(contactEmailSendDto.email)
                    .subject(contactEmailSendDto.subject)
                    .name(contactEmailSendDto.name)
                    .message(contactEmailSendDto.message)
                    .build();

            System.out.println(contact);

            MimeMessage message=javaMailSender.createMimeMessage();
            MimeMessageHelper messageHelper= new MimeMessageHelper(message, true, "UTF-8");

            messageHelper.setFrom(Config.USERNAME);
//            messageHelper.setTo(contact.getEmail());
            messageHelper.setTo(Config.USERNAME);
//
//            String html= Files.readString(
//                    new ClassPathResource("templates/welcome.html")
//                        .getFile()
//                        .toPath(),
//                    StandardCharsets.UTF_8);
//
//            html=html.replace("{{name}}",contact.getName());
//            messageHelper.setText(html,true);
            messageHelper.setText(contact.toString());
            javaMailSender.send(message);
            contactRepository.save(contact);
            return true;
        }catch(Exception e){
            System.out.println("ERROR: "+e.getMessage());
            return false;
        }
    }
}
