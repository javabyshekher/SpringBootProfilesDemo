package in.ashokit.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("test")
public class TestEmailService implements EmailService {
    @Value("${test.email:xyz@gmail.com}")
    private String email;

    @Override
    public String sendEmail() {
        return "Email sent with TestEmailService to : " +email;
    }
}
