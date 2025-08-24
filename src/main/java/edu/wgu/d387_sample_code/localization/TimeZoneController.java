package edu.wgu.d387_sample_code.localization;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.ZonedDateTime;

@RestController
@RequestMapping("/api")
public class TimeZoneController {

    private TimeZone timeZone;

    @Autowired
    public TimeZoneController(TimeZone timeZone) {
        this.timeZone = timeZone;
    };

    @GetMapping("/TimeZone")
    public String getTimeZone() {
        return timeZone.getTimeZone();
    }



}
