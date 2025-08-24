package edu.wgu.d387_sample_code.localization;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Locale;

@RestController
@RequestMapping("/api")
public class WelcomeMessageController {

    @Autowired
    private WelcomeMessage displayMessage;


    @GetMapping("/welcome-Eng")
    public String getWelcomeMessageEng(Locale locale) {
        locale = Locale.US;
        return displayMessage.getWelcomeMessage(locale);
    }

    @GetMapping("/welcome-Fr")
    public String getWelcomeMessageFr(Locale locale) {
        locale = Locale.CANADA_FRENCH;
        return displayMessage.getWelcomeMessage(locale);
    }
}
