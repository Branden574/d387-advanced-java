package edu.wgu.d387_sample_code;

import edu.wgu.d387_sample_code.util.TimeZoneConverter;

import java.time.LocalTime;

public class PresentationTimeDisplay {

    public static void main(String[] args) {
        // Example presentation time in Eastern Time (ET)
        LocalTime presentationTimeET = LocalTime.of(14, 0); // 2:00 PM ET

        TimeZoneConverter.displayPresentationTimes(presentationTimeET);
    }
}
