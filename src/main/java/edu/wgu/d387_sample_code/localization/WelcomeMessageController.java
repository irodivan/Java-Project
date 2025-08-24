package edu.wgu.d387_sample_code.localization;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import java.util.Locale;

@RestController
@RequestMapping("/api")
public class WelcomeMessageController {

    @Autowired
    private WelcomeMessage displayMessage; // Autowire the DisplayMessage class


    @GetMapping("/welcome-Eng")
    public String getWelcomeMessageUS(Locale locale) {
        locale = Locale.US;
        String welcomeMessage = displayMessage.getWelcomeMessage(locale);
        return welcomeMessage;
    }

    @GetMapping("/welcome-Fr")
    public String getWelcomeMessageFr(Locale locale) {
        locale = Locale.CANADA_FRENCH;
        String welcomeMessage = displayMessage.getWelcomeMessage(locale);
        return welcomeMessage;
    }
}
