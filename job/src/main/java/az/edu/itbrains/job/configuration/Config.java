package az.edu.itbrains.job.configuration;

import org.modelmapper.ModelMapper;
import org.modelmapper.config.Configuration.AccessLevel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

import java.util.Properties;

@Configuration
public class Config {
    public static final String USERNAME="d.toretto59@yahoo.com";
    private static final String PASSWORD="tmrjfbjcawohjqvi";
    public static final String HOST="smtp.mail.yahoo.com";

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper= new ModelMapper();
        modelMapper.getConfiguration()
                .setFieldMatchingEnabled(true)
                .setFieldAccessLevel(AccessLevel.PRIVATE);
        return modelMapper;
    }
    @Bean
    public JavaMailSender getJavaMailSender() {
        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
        mailSender.setHost(Config.HOST);
        mailSender.setPort(587);

        mailSender.setUsername(Config.USERNAME);
        mailSender.setPassword(Config.PASSWORD);

        Properties props = mailSender.getJavaMailProperties();
        props.put("mail.smtp.host", Config.HOST);
        props.put("mail.transport.protocol", "smtp");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.debug", "true");

        return mailSender;
    }

}