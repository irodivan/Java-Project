package edu.wgu.d387_sample_code;

import edu.wgu.d387_sample_code.localization.WelcomeMessage;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import java.util.Locale;

@SpringBootApplication
public class D387SampleCodeApplication {

	public static void main(String[] args) {
		SpringApplication.run(D387SampleCodeApplication.class, args);

        //English and French message threads
        WelcomeMessage welcomeMessage = new WelcomeMessage();

        Thread threadEng = new Thread(() -> {
            Locale locale = Locale.US;
            String message = welcomeMessage.getWelcomeMessage(locale);
            System.out.println("English Thread: " + message);
        });
        threadEng.start();

        Thread threadFr = new Thread(() -> {
            Locale locale = Locale.CANADA_FRENCH;
            String message = welcomeMessage.getWelcomeMessage(locale);
            System.out.println("French Thread: " + message);
        });
        threadFr.start();
	}

}
