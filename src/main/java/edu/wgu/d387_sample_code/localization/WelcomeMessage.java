package edu.wgu.d387_sample_code.localization;

import lombok.extern.apachecommons.CommonsLog;
import org.springframework.stereotype.Component;

import java.util.Locale;
import java.util.ResourceBundle;

@Component
public class WelcomeMessage{

        public String getWelcomeMessage(Locale locale) {
            ResourceBundle resourceBundle = ResourceBundle.getBundle("welcome", locale);
            return resourceBundle.getString("welcomeMessage");
        }
}
