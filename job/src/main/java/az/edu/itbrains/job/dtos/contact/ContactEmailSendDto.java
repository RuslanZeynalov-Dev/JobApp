package az.edu.itbrains.job.dtos.contact;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ContactEmailSendDto {
    public String message;
    public String name;
    public String email;
    public String subject;

    @Override
    public String toString() {
        return "ContactEmailSendDto{" +
                "message='" + message + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", subject='" + subject + '\'' +
                '}';
    }
}
