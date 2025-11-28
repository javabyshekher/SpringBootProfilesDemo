package in.ashokit.api;

import in.ashokit.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmailRestController {
    @Autowired(required = false)
    EmailService emailService;

    @GetMapping("/send")
    public String sendEmail() {
        return emailService.sendEmail();
    }
}
