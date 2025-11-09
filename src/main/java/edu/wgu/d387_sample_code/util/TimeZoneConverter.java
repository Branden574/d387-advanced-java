package edu.wgu.d387_sample_code.util;

import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class TimeZoneConverter {

    public static String convertAndFormatTime(LocalTime time, ZoneId fromZone, ZoneId toZone) {
        ZonedDateTime fromZonedDateTime = time.atDate(java.time.LocalDate.now()).atZone(fromZone);
        ZonedDateTime toZonedDateTime = fromZonedDateTime.withZoneSameInstant(toZone);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        return toZonedDateTime.format(formatter);
    }

    public static String convertAndFormatTimeWithSeconds(LocalTime time, ZoneId fromZone, ZoneId toZone) {
        ZonedDateTime fromZonedDateTime = time.atDate(java.time.LocalDate.now()).atZone(fromZone);
        ZonedDateTime toZonedDateTime = fromZonedDateTime.withZoneSameInstant(toZone);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm:ss a"); // 12-hour with seconds + AM/PM
        return toZonedDateTime.format(formatter);
    }

    public static void displayPresentationTimes(LocalTime presentationTimeET) {
        ZoneId zoneET = ZoneId.of("America/New_York");
        ZoneId zoneMT = ZoneId.of("America/Denver");
        ZoneId zoneUTC = ZoneId.of("UTC");

        String timeET = convertAndFormatTime(presentationTimeET, zoneET, zoneET);
        String timeMT = convertAndFormatTime(presentationTimeET, zoneET, zoneMT);
        String timeUTC = convertAndFormatTime(presentationTimeET, zoneET, zoneUTC);

        System.out.println("Online Live Presentation Times:");
        System.out.println("ET: " + timeET);
        System.out.println("MT: " + timeMT);
        System.out.println("UTC: " + timeUTC);
    }

    public static String getDetailedPresentationMessage(LocalTime presentationTimeET,
            String hotelName,
            String dateStr) {
        ZoneId zoneET = ZoneId.of("America/New_York");
        ZoneId zoneMT = ZoneId.of("America/Denver");
        ZoneId zoneUTC = ZoneId.of("UTC");

        String timeET = convertAndFormatTimeWithSeconds(presentationTimeET, zoneET, zoneET);
        String timeMT = convertAndFormatTimeWithSeconds(presentationTimeET, zoneET, zoneMT);
        String timeUTC = convertAndFormatTimeWithSeconds(presentationTimeET, zoneET, zoneUTC);

        StringBuilder sb = new StringBuilder();
        sb.append("Join us for an online live presentation held at\n");
        sb.append("the ").append(hotelName).append(" on ").append(dateStr).append(" at ").append(timeET).append("\n");
        sb.append("Eastern Time|").append(timeMT).append(" Mountain Time|").append(timeUTC);

        return sb.toString();
    }

}
