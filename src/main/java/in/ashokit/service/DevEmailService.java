package in.ashokit.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")
public class DevEmailService implements EmailService {
    @Value("${dev.email:abc@gmail.com}")
    private String email;

    @Override
    public String sendEmail() {
        return "Email sent with DevEmailService to : " +email;
    }
}
