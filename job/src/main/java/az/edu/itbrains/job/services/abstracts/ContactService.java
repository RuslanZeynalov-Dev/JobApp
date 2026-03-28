package az.edu.itbrains.job.services.abstracts;

import az.edu.itbrains.job.dtos.contact.ContactEmailSendDto;

public interface ContactService {
    boolean sendContactMessage(ContactEmailSendDto contactEmailSendDto);
}
