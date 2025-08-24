package edu.wgu.d387_sample_code.localization;

import org.springframework.stereotype.Component;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class TimeZone {

    public String getTimeZone () {
        ZonedDateTime etInstant = ZonedDateTime.now(ZoneId.of("America/New_York"));
        ZonedDateTime mtInstant = etInstant.withZoneSameInstant(ZoneId.of("America/Denver"));
        ZonedDateTime utcInstant = mtInstant.withZoneSameInstant(ZoneId.of("UTC"));

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

        String formattedutc = utcInstant.format(formatter);
        String formattedet = etInstant.format(formatter);
        String formattedmt = mtInstant.format(formatter);
        return "EST: " + formattedet + " MT: " + formattedmt + " UTC: " + formattedutc;
    }
}
