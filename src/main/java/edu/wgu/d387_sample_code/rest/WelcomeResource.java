package edu.wgu.d387_sample_code.rest;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;
import java.util.ResourceBundle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import edu.wgu.d387_sample_code.util.TimeZoneConverter;

@RestController
@CrossOrigin
@RequestMapping("/api/welcome")
public class WelcomeResource {

    @Autowired
    private MessageSource messageSource;

    @GetMapping("/message")
    public String getWelcomeMessage(@RequestParam(name = "lang", defaultValue = "en") String lang) {
        Locale locale = new Locale(lang);
        // return messageSource.getMessage("welcome.message", null, locale);
        ResourceBundle bundle = ResourceBundle.getBundle("messages", locale);
        return bundle.getString("welcome.message");
    }

    @GetMapping("/presentation-message")
    public ResponseEntity<String> getPresentationMessage(
            @RequestParam(name = "time", defaultValue = "12:30:00") String timeStr,
            @RequestParam(name = "hotel", defaultValue = "London Hotel") String hotel,
            @RequestParam(name = "date", defaultValue = "Oct 11, 2023") String date) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        try {
            LocalTime presentationTimeET = LocalTime.parse(timeStr, formatter);
            String message = TimeZoneConverter.getDetailedPresentationMessage(presentationTimeET, hotel, date);
            return ResponseEntity.ok(message);
        } catch (DateTimeParseException e) {
            return ResponseEntity.badRequest().body("Invalid time format. Use HH:mm:ss, e.g. 14:30:00");
        }
    }

    
}
